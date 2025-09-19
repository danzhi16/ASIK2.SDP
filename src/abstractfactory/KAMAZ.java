package abstractfactory;

public class KAMAZ implements Truck{
    @Override
    public void drive() {
        System.out.println("KAMAZ is driving");
    }

    @Override
    public void stop() {
        System.out.println("KAMAZ is stopping");
    }
}
