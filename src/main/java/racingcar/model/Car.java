package racingcar.model;

import racingcar.generator.CarMoveRandomNumberGenerator;
import racingcar.generator.RandomNumberGenerator;

public class Car {
    private static final int CAR_NAME_LENGTH_MAX = 5;
    private static final int MOVE_THRESHOLD = 4;

    private final String name;
    private int position;
    private final RandomNumberGenerator randomNumberGenerator;

    public Car(final String name) {
        validateCarNameIsNull(name);
        validateCarNameLength(name);

        this.name = name;
        this.position = 0;
        this.randomNumberGenerator = new CarMoveRandomNumberGenerator();
    }

    public Car(RandomNumberGenerator randomNumberGenerator, final String name) {
        validateCarNameIsNull(name);
        validateCarNameLength(name);

        this.name = name;
        this.position = 0;
        this.randomNumberGenerator = randomNumberGenerator;
    }

    private void validateCarNameIsNull(final String carName) {
        if(carName == null || carName.isBlank()) {
            throw new IllegalArgumentException("자동차 이름에 공백은 안돼요.");
        }
    }

    private void validateCarNameLength(final String carName) {
        if(carName.length() > CAR_NAME_LENGTH_MAX) {
            throw new IllegalArgumentException("자동차 이름은 5글자 이하로만 가능해요.");
        }
    }

    public void judgeMove() {
        final int randomNumber = randomNumberGenerator.pickRandomNumber(RandomNumberGenerator.MIN_RANDOM_NUMBER, RandomNumberGenerator.MAX_RANDOM_NUMBER);

        if(randomNumber >= MOVE_THRESHOLD) {
            increasePosition();
        }
    }

    public void increasePosition() {
        this.position++;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
