package factorymethod;

public class Start {

    public static void main(String[] args) {

        CarSelector carSelector = new CarSelector();

        Car car = carSelector.getCar(RoadType.Roadtype.CITY);
        car.drive();
        car.stop();

        car = carSelector.getCar(RoadType.Roadtype.OFF_ROAD);
        car.drive();
        car.stop();

        car = carSelector.getCar(RoadType.Roadtype.RACE);
        car.drive();
        car.stop();
    }

}
