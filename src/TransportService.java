import java.util.ArrayList;

public class TransportService {
    private String city;
    private ArrayList<Bus> buses;
    private ArrayList<Passenger> passengers;

    public TransportService(String city) {
        this.city = city;
        this.buses = new ArrayList<>();
        this.passengers = new ArrayList<>();
    }

    public String getCity() {
        return city;
    }

    public void setCity() {
        this.city = city;
    }

    public ArrayList<Bus> getBuses() {
        return buses;
    }

    public void addBus(Bus bus) {
        buses.add(bus);
    }

    public void addPassenger(Passenger passenger) {
        passengers.add(passenger);
    }

    public Bus findBusById(int busId) {
        for (Bus b : buses) {
            if (b.getBusId() == busId) {
                return b;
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

    public void boardPassengerToBus(int cardId, int busId, double fare) {
        Passenger passenger = findPassengerByCardId(cardId);
        Bus bus = findBusById(busId);

        if (passenger == null) {
            System.out.println("Commuter with card " + cardId + " not found.");
            return;
        }
        if (bus == null) {
            System.out.println("Bus with id " + busId + " not found.");
            return;
        }

        if (passenger.payFare(fare)) {
            boolean boarded = bus.boardPassenger();
            if (boarded) {
                System.out.println(passenger.getName() +
                        " boarded bus " + bus.getBusId() +
                        " and paid " + fare);
            }
        }
    }

    public void printStatus() {
        System.out.println("Transport Service in " + city);
        System.out.println("Buses:");
        for (Bus b : buses) {
            System.out.println("  " + b);
        }
        System.out.println("Passengers:");
        for (Passenger p : passengers) {
            System.out.println("  " + p);
        }
    }
}
