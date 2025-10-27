package racingcar.validation;

import static racingcar.validation.Exceptions.MOVE_COUNT_TOO_LOW;

public class MoveNumberValidator implements Validator<Integer> {
    private static final int MIN_MOVE_NUMBER = 1;

    @Override
    public void validate(Integer moveNumber) {
        validateMoveNumber(moveNumber);
    }

    private void validateMoveNumber(int moveNumber) {
        if (moveNumber < MIN_MOVE_NUMBER) {
            throw new IllegalArgumentException(MOVE_COUNT_TOO_LOW.getMessage());
        }
    }
}
