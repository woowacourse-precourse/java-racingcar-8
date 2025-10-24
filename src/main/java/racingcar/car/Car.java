package racingcar.car;

public class Car {
    private final String name;
    private CarState state;

    public Car(String name) {
        this.name = name;
        this.state = CarState.STOP;
    }

    public String getName() {
        return name;
    }

    public void forward() {
        this.state = CarState.FORWOARD;
    }

    public void stop() {
        this.state = CarState.STOP;
    }
}
