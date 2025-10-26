package racingcar.car;

import racingcar.move.Move;

import static racingcar.errorMessage.CarErrorMessage.*;
import static racingcar.car.CarConstants.*;

public class Car {
    private final String name;
    private int score;
    private final Move move;

    public Car(String name, Move move) {
        validateCarName(name);
        this.name = name;
        this.move = move;
        score=0;
    }

    public CarScoreInfo move() {
        score += move.move();
        return new CarScoreInfo(name, score);
    }

    private void validateCarName(String inputCarNames){
        validateCarLength(inputCarNames);
        validateNameFormat(inputCarNames);
    }

    private void validateCarLength(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(CAR_NAME_IS_NULL);
        }

        if(name.length()>CAR_MAX_LENGTH) {
            throw new IllegalArgumentException(String.format(OVER_CAR_LENGTH,CAR_MAX_LENGTH));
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
