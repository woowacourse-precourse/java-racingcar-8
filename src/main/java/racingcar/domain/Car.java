package racingcar.domain;

public class Car {

    private static final int MIN_VALUE_TO_MOVE = 4; // 자동차가 움직이는 최소 숫자

    private final String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void move(int randomNumber) {
        if (randomNumber >= MIN_VALUE_TO_MOVE) { position++; }
    }
}
