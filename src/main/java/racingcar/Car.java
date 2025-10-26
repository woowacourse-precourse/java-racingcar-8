package racingcar;

public class Car {
    private final String carName;
    private int position = 0;

    public void move(int randomN) {
        if (randomN >= 4) {
            position++;
        }
    }

    public Car(String carName) {
        this.carName = carName;
    }

    public String getCarName() {
        return carName;
    }

    public int getPosition() {
        return position;
    }
}
