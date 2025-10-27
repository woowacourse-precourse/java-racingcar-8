package racingcar;

public class Car {
    String name;
    int count;

    public Car(String name) {
        this.name = name;
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public void moveFront() {
        this.count++;
    }
}
