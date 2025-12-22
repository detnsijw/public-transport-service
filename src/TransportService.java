import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TransportService {
    private String city;
    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private ArrayList<Passenger> passengers = new ArrayList<>();

    public TransportService(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    public void setCity() {
        this.city = city;
    }

    public List<Vehicle> getVehilces() {
        return vehicles;
    }

    public List<Passenger> getPassengers() {
        return passengers;
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void addPassenger(Passenger passenger) {
        passengers.add(passenger);
    }

    public Vehicle findVehicleById(int id) {
        for (Vehicle v : vehicles) {
            if (v.getId() == id) {
                return v;
            }
        }
        return null;
    }

    public Passenger findPassengerByCardId(int cardId) {
        for (Passenger p : passengers) {
            if (p.getCardId() == cardId) {
                return p;
            }
        }
        return null;
    }

    public List<Bus> filterBusesByRoute(String route) {
        return vehicles.stream()
                .filter(v -> v instanceof Bus)
                .map(v -> (Bus) v)
                .filter(b -> b.getRouteName().equalsIgnoreCase(route))
                .collect(Collectors.toList());
    }

    public List<Passenger> filterPassengersByMinBalance(double minBalance) {
        return passengers.stream()
                .filter(c -> c.getBalance() >= minBalance)
                .collect(Collectors.toList());
    }

    public void sortVehiclesByRouteThenId() {
        vehicles.sort(Comparator
                .comparing(Vehicle::getRouteName, String.CASE_INSENSITIVE_ORDER)
                .thenComparingInt(Vehicle::getId));
    }

    public void sortBusesByCapacityDesc() {
        vehicles.sort((a, b) -> {
            int ca = (a instanceof Bus) ? ((Bus) a).getCapacity() : Integer.MIN_VALUE;
            int cb = (b instanceof Bus) ? ((Bus) b).getCapacity() : Integer.MIN_VALUE;
            return Integer.compare(cb, ca); // desc
        });
    }

    public boolean boardToBus(int cardId, int busId, double baseFare) {
        Passenger p = findPassengerByCardId(cardId);
        Vehicle v = findVehicleById(busId);

        if (p == null || !(v instanceof Bus)) {
            return false;
        }

        Bus bus = (Bus) v;
        if (!p.payFare(baseFare)) {
            return false;
        }

        return bus.boardPassenger();
    }

    public void printStatus() {
        System.out.println("=== " + city + " Transport Service ===");
        System.out.println("Vehicles:");
        for (Vehicle v : vehicles) {
            System.out.println("  " + v);
        }
        System.out.println("Passengers:");
        for (Passenger p : passengers) {
            System.out.println("  " + p);
        }
    }
}
