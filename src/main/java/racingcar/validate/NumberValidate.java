package racingcar.validate;

public class NumberValidate {
    public static int count(String input) {
        try {
            int round = Integer.parseInt(input);
            overZero(round);
            return round;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도할 횟수는 0보다 큰 정수만 가능합니다.");
        }
    }

    private static void overZero(int round) {
        if (round <= 0) {
            throw new IllegalArgumentException("시도할 횟수는 0보다 큰 정수만 가능합니다.");
        }
    }
}
