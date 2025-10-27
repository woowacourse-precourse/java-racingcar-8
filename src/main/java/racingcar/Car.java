package racingcar;

public class Car {
    String name;
    int count;

    public Car(String name) {
        this.name = name;
        this.count = 0;
    }

    public void moveFront() {
        this.count++;
    }
}
