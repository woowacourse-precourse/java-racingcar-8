package racingcar.validate;

public class NumberValidate {
    public static int count(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도할 횟수는 0보다 큰 정수만 가능합니다.");
        }
    }
}
