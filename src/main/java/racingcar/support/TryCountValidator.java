package racingcar.support;

import static java.lang.Integer.parseInt;

public class TryCountValidator {
    public TryCountValidator() {}

    public int countValidate(String inputStr) {
        int count;

        if (inputStr.isEmpty())
            throw new IllegalArgumentException("시도 횟수는 입력되어야 합니다.");

        try {
            count = parseInt(inputStr.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        if (count<1 || count>9999) {
            throw new IllegalArgumentException("시도 횟수는 1~9999 사이 정수여야 합니다.");
        }

        return count;
    }
}
