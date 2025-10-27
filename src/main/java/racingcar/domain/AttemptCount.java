package racingcar.domain;

public class AttemptCount {
    private static final String ERROR_ATTEMPT_COUNT_MIN = "시도할 횟수는 1이상이여야 합니다.";
    private static final String ERROR_ATTEMPT_COUNT_NUMERIC_ONLY = "숫자만 입력해주세요.";

    private final int value;

    private AttemptCount(int value) {
        this.value = value;
    }

    public static AttemptCount from(String raw) {
        if (raw == null || !raw.matches("\\d+")) {
            throw new IllegalArgumentException(ERROR_ATTEMPT_COUNT_NUMERIC_ONLY);
        }
        int parsed = Integer.parseInt(raw);
        if (parsed < 1) {
            throw new IllegalArgumentException(ERROR_ATTEMPT_COUNT_MIN);
        }
        return new AttemptCount(parsed);
    }

    public int value() {
        return value;
    }
}
