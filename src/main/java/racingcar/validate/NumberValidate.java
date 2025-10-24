package racingcar.validate;

public class NumberValidate {
    public static int count(String input) {
        try {
            validateEmpty(input); //공백 검사
            int round = Integer.parseInt(input); // 문자열 -> 숫자 변환
            overZero(round); // 0이상 검사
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

    private static void validateEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("시도할 횟수는 비워둘 수 없습니다.");
        }
    }
}
