package racingcar.domain;

public class Car {

    private int position = 0;
    private final String name;

    public int position() {
        return position;
    }

    public String name() {
        return name;
    }

    public Car(String name) {
        this.name = name;
    }

    public void move(int randomNumber) {
        if (randomNumber >= 4) {
            position++;
        }
    }


}
