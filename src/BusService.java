import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BusService {
    public void addBus(Bus bus) throws SQLException {
        String sql = """
                INSERT INTO bus(id, route_name, capacity, current_passengers)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bus.getId());
            ps.setString(2, bus.getRouteName());
            ps.setInt(3, bus.getCapacity());
            ps.setInt(4, bus.getCurrentPassengers());

            ps.executeUpdate();
        }
    }

    public Bus getBusById(int id) throws SQLException {
        String sql = "SELECT * FROM bus WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Bus bus = new Bus(
                        rs.getInt("id"),
                        rs.getString("route_name"),
                        rs.getInt("capacity")
                );

                int passengers = rs.getInt("current_passengers");
                for (int i = 0; i < passengers; i++) {
                    bus.boardPassenger();
                }

                return bus;
            }
            return null;
        }
    }

    public List<Bus> getAllBuses() throws SQLException {
        List<Bus> buses = new ArrayList<>();
        String sql = "SELECT * FROM bus";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Bus bus = new Bus(
                        rs.getInt("id"),
                        rs.getString("route_name"),
                        rs.getInt("capacity")
                );

                int passengers = rs.getInt("current_passengers");
                for (int i = 0; i < passengers; i++) {
                    bus.boardPassenger();
                }

                buses.add(bus);
            }
        }
        return buses;
    }

    public void updatePassengers(int busId, int passengers) throws SQLException {
        String sql = """
                UPDATE bus
                SET current_passengers = ?
                WHERE id = ?
                """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, passengers);
            ps.setInt(2, busId);
            ps.executeUpdate();
        }
    }

    public void deleteBus(int busId) throws SQLException {
        String sql = "DELETE FROM bus WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, busId);
            ps.executeUpdate();
        }
    }

    public void addPassenger(Passenger passenger) throws SQLException {
        String sql = """
                INSERT INTO passenger(card_id, name, balance)
                VALUES (?, ?, ?)
                """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, passenger.getCardId());
            ps.setString(2, passenger.getName());
            ps.setDouble(3, passenger.getBalance());

            ps.executeUpdate();
        }
    }

    public Passenger getPassengerById(int cardId) throws SQLException {
        String sql = "SELECT * FROM passenger WHERE card_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cardId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Passenger(
                        rs.getString("name"),
                        rs.getInt("card_id"),
                        rs.getDouble("balance")
                );
            }
            return null;
        }
    }

    public List<Passenger> getAllPassengers() throws SQLException {
        List<Passenger> passengers = new ArrayList<>();
        String sql = "SELECT * FROM passenger";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Passenger passenger = new Passenger(
                        rs.getString("name"),
                        rs.getInt("card_id"),
                        rs.getDouble("balance")
                );
                passengers.add(passenger);
            }
        }
        return passengers;
    }

    public boolean boardPassenger(Bus bus, Passenger passenger, double fare)
            throws SQLException {

        if (bus == null || passenger == null) return false;

        if (!passenger.payFare(fare)) return false;
        if (!bus.boardPassenger()) return false;

        updatePassengers(bus.getId(), bus.getCurrentPassengers());
        updatePassengerBalance(passenger.getCardId(), passenger.getBalance());

        return true;
    }

    public boolean exitPassenger(Bus bus) throws SQLException {
        if (bus == null) return false;

        boolean exited = bus.exitPassenger();
        if (exited) {
            updatePassengers(bus.getId(), bus.getCurrentPassengers());
        }
        return exited;
    }

    private void updatePassengerBalance(int cardId, double balance)
            throws SQLException {

        String sql = """
                UPDATE passenger
                SET balance = ?
                WHERE card_id = ?
                """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, balance);
            ps.setInt(2, cardId);
            ps.executeUpdate();
        }
    }
}