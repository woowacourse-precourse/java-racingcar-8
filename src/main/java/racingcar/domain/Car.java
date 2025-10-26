package racingcar.domain;

public class Car {
    private static final Integer INITIAL_CAR_SCORE = 0;

    private final String carName;
    private int score;

    public Car(String carName) {
        this.carName = carName;
        this.score = INITIAL_CAR_SCORE;
    }

    public static Car create(String carName) {
        return new Car(carName);
    }
}
