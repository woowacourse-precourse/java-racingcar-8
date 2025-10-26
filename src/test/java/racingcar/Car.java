package racingcar;

public class Car {
    private String name;
    private int dist;

    private Car(){};
    public Car(String carName) {
        name = carName;
        dist = 0;
    }

    public String getName() {
        return name;
    }


}
