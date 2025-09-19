package abstractfactory;

public class KazakhFactory implements TransportFactory {
    @Override
    public Truck createTruck() {
        return new RAM();
    }

    @Override
    public AirCraft createAirCraft() {
        return new BOI707();
    }

}
