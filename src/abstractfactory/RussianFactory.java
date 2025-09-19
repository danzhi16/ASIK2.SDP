package abstractfactory;

public class RussianFactory implements TransportFactory {
    @Override
    public Truck createTruck() {
        return new KAMAZ();
    }

    @Override
    public AirCraft createAirCraft() {
        return new SU57();
    }
}
