package racingcar;

public class Car {
    String name;
    int pos;

    public Car(String name) {
        this.name = name;
        this.pos = 0;
    }

    public void move() {
        this.pos++;
    }
}
