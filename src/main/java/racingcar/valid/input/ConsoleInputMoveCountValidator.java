package racingcar.valid.input;

import racingcar.valid.Validator;

public class ConsoleInputMoveCountValidator implements Validator {

    private static final int MAX_RANGE = 1001;
    private static final int MIN_RANGE = 0;

    @Override
    public void valid(String consoleInput) {

        int moveCount = Integer.parseInt(consoleInput);

        moveRangeValid(moveCount);
    }

    private void moveRangeValid(int moveCount) {
        if (moveCount <= MIN_RANGE) {
            throw new IllegalArgumentException("움직일 범위는 1 이상이여야 합니다.");
        }

        if (moveCount >= MAX_RANGE) {
            throw new IllegalArgumentException("움직일 범위는 1000 이하이여야 합니다.");
        }
    }
}

