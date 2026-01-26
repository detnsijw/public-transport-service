public class Main {
    public static void main(String[] args){
        BusService busService = new BusService();

        try {
            Bus bus = new Bus(1, "Route 12", 40);
            Passenger passenger1 = new Passenger("Azamat", 101, 200);
            Passenger passenger2 = new Passenger("Aruzhan", 102, 50);

            busService.addBus(bus);
            busService.addPassenger(passenger1);
            busService.addPassenger(passenger2);

            Bus dbBus = busService.getBusById(1);
            Passenger p1 = busService.getPassengerById(101);
            Passenger p2 = busService.getPassengerById(102);

            System.out.println("Initial state:");
            System.out.println(dbBus);
            System.out.println(p1);
            System.out.println(p2);

            System.out.println("\nBoarding passengers:");

            System.out.println("Azamat boarded: " +
                    busService.boardPassenger(dbBus, p1, 80));

            System.out.println("Aruzhan boarded: " +
                    busService.boardPassenger(dbBus, p2, 80));

            System.out.println("\nAfter boarding:");
            System.out.println(dbBus);
            System.out.println(p1);
            System.out.println(p2);

            System.out.println("\nPassenger exit:");
            System.out.println("Passenger exited: " +
                    busService.exitPassenger(dbBus));

            System.out.println("\nFinal state:");
            System.out.println(dbBus);
            System.out.println(p1);
            System.out.println(p2);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
