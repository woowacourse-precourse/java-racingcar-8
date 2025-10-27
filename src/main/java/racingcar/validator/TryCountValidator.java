package racingcar.validator;

public final class TryCountValidator {

    private TryCountValidator() {
    }

    public static int parseAndValidate(String input) {
        int v;
        try {
            v = Integer.parseInt(input.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다.");
        }
        if (v <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        return v;
    }
}
