package racingcar;

public class Car {

    private String name;
    private int point = 0;

    public Car(String name) {
        this.name = name;

    }

    public String getName() {
        return name;
    }

    public int getPoint() {
        return point;
    }
}
