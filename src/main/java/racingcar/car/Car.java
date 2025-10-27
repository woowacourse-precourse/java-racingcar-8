package racingcar.car;

import static racingcar.car.CarConstants.CAR_MAX_LENGTH;
import static racingcar.car.CarConstants.CAR_NAME_DELIMITER;
import static racingcar.car.CarConstants.CAR_NAME_FORMAT_REGEXP;
import static racingcar.errorMessage.CarErrorMessage.CAR_NAME_IS_NULL;
import static racingcar.errorMessage.CarErrorMessage.INVALID_CAR_NAME_FORMAT;
import static racingcar.errorMessage.CarErrorMessage.OVER_CAR_LENGTH;

import racingcar.move.Move;

public class Car {
    private final String name;
    private final Move move;
    private int score;

    public Car(String name, Move move) {
        validateCarName(name);
        this.name = name;
        this.move = move;
        score = 0;
    }

    public void move() {
        score += move.move();
    }

    private void validateCarName(String inputCarNames) {
        validateCarLength(inputCarNames);
        validateNameFormat(inputCarNames);
    }

    private void validateCarLength(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(CAR_NAME_IS_NULL);
        }

        if (name.length() > CAR_MAX_LENGTH) {
            throw new IllegalArgumentException(String.format(OVER_CAR_LENGTH, CAR_MAX_LENGTH));
        }
    }

    public void validateNameFormat(String input) {
        if (!input.matches(CAR_NAME_FORMAT_REGEXP)) {
            throw new IllegalArgumentException(String.format(INVALID_CAR_NAME_FORMAT, CAR_NAME_DELIMITER));
        }
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }
}
