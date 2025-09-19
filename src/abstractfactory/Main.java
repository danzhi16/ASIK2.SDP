package abstractfactory;

public class Main {

    private static TransportFactory factory;

    public static void main(String[] args) {


//       если true тогда казахская фабрика, если false  российская
        if (true) {
            factory = new KazakhFactory();
        } else {
            factory = new RussianFactory();
        }

        AirCraft aircraft = factory.createAirCraft();
        Truck truck = factory.createTruck();

        aircraft.flight();
        truck.drive();
    }
}
