public class Main {
    public static void main(String[] args){
        TransportService service = new TransportService("Astana");

        Bus b1 = new Bus(1, "АО Газмашаппарат - ж/м Кирпичный", 40);
        Bus b2 = new Bus(2, "ЖК Burabay - Парк Коктал", 35);

        service.addBus(b1);
        service.addBus(b2);

        Passenger p1 = new Passenger("Arman", 1, 250);
        Passenger p2 = new Passenger("Margulan", 2, 200);

        service.addPassenger(p1);
        service.addPassenger(p2);

        System.out.println("Status:");
        service.printStatus();

        service.boardPassengerToBus(1, 1, 110);
        service.boardPassengerToBus(1, 2, 110);

        System.out.println("Status after boarding:");
        service.printStatus();
    }
}
