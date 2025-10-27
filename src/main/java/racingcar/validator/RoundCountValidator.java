package racingcar.validator;

public class RoundCountValidator {
    public static int validate(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("라운드 횟수를 입력하세요.");
        }
        try {
            int n = Integer.parseInt(input.trim());
            if (n <= 0) {
                throw new IllegalArgumentException("라운드 횟수는 1 이상의 정수여야 합니다.");
            }
            return n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("라운드 횟수는 정수로 입력하세요.");
        }
    }
}