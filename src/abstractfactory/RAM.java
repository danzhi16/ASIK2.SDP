package abstractfactory;

public class RAM implements Truck{
    @Override
    public void drive() {
        System.out.println("RAM is driving");
    }

    @Override
    public void stop() {
        System.out.println("RAM is stopping");
    }
}
