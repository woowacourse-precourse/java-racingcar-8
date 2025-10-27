package racingcar.util;

public class Validator {

    public int tryCountInput (String tryNumber) {
        int number;
        try {
            number = Integer.parseInt(tryNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도할 횟수는 정수만 입력 가능합니다.");
        }

        if (number <= 0) {
            throw new IllegalArgumentException("시도할 횟수는 1 이상 가능합니다.");
        }

        return number;

    }

}
