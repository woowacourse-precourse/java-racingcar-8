package racingcar.controller;

public class InputValidator {

    public static int validateRoundCount(String roundCountInput) {
        try {
            int roundCount = Integer.parseInt(roundCountInput);
            if (roundCount <= 0) {
                throw new IllegalArgumentException("시도할 횟수는 1 이상이어야 합니다.");
            }
            return roundCount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도할 횟수는 숫자만 가능합니다.");
        }
    }
}
