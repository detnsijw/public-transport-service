import java.util.List;

public class Main {
    public static void main(String[] args){
        TransportService service = new TransportService("Astana");

        Bus b1 = new Bus(1, "АО Газмашаппарат - ж/м Кирпичный", 40);
        Bus b2 = new Bus(2, "ЖК Burabay - Парк Коктал", 35);

        service.addVehicle(b1);
        service.addVehicle(b2);

        Passenger p1 = new Passenger("Arman", 1, 250);
        Passenger p2 = new StudentPassenger("Margulan", 2, 500, 0.6);

        service.addPassenger(p1);
        service.addPassenger(p2);

        System.out.println("Initial:");
        service.printStatus();

        System.out.println("\nBoarding:");
        System.out.println("Arman -> bus1: " + service.boardToBus(1, 1, 80));
        System.out.println("Margulan(student) -> bus1: " + service.boardToBus(2, 1, 80));

        service.boardToBus(1, 1, 110);
        service.boardToBus(1, 2, 110);

        System.out.println("\nAfter boarding:");
        service.printStatus();

        System.out.println("\nSearch vehicle id=2:");
        System.out.println(service.findVehicleById(2));

        System.out.println("\nFilter buses by route 'АО Газмашаппарат - ж/м Кирпичный':");
        List<Bus> route = service.filterBusesByRoute("АО Газмашаппарат - ж/м Кирпичный");
        for (Bus b : route) {
            System.out.println("  " + b);
        }

        System.out.println("\nSort vehicles by route then id:");
        service.sortVehiclesByRouteThenId();
        service.printStatus();
    }
}
