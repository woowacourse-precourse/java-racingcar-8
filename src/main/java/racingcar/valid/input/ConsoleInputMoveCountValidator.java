package racingcar.valid.input;

public class ConsoleInputMoveCountValidator {

    public void valid(String consoleInput) {

        int moveCount = Integer.parseInt(consoleInput);

        moveRangeValid(moveCount);
    }

    private void moveRangeValid(int moveCount) {
        if (moveCount <= 0) {
            throw new IllegalArgumentException("움직일 범위는 1 이상이여야 합니다.");
        }

        if (moveCount >= 1001) {
            throw new IllegalArgumentException("움직일 범위는 1000 이하이여야 합니다.");
        }
    }
}

