package racingcar.domain;

public class Attempts {
    private final int attemptCount;

    private Attempts(int attemptCount) {
        this.attemptCount = attemptCount;
    }

    public static Attempts of(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수를 입력해야 합니다");
        }

        final int count;
        try {
            count = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 양의 정수여야 합니다");
        }

        if (count <= 0) {
            throw new IllegalArgumentException("시도 횟수는 양의 정수여야 합니다");
        }

        return new Attempts(count);
    }

    public int toInt() {
        return attemptCount;
    }
}
