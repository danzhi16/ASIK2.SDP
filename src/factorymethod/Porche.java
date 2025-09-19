package factorymethod;

public class Porche implements Car {

    @Override
    public void drive() {
        System.out.println("Drive speed 120km/h");
    }
    @Override
    public void stop() {
        System.out.println("Stopped at 3 seconds");
    }

}
