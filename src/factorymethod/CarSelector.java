package factorymethod;

public class CarSelector {

    public Car getCar(RoadType.Roadtype roadType) {
        Car car = null;
        switch (roadType) {
            case CITY:
                car = new Porche();
                break;
            case OFF_ROAD:
                car = new Jeep();
                break;
            case RACE   :
                car = new NewJeep();
                break;
        }
        return car;
    }
}
