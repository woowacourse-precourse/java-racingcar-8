package racingcar.domain.model;

public class Car {

    private Car() {}

    private Car(String name) {
        this.name = name;
        this.position = 0;
    }

    private String name;

    private int position;

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public static Car create(String name) {
        return new Car(name);
    }

    public void move() {
        this.position += 1;
    }

}
