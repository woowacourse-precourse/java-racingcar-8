package racingcar;

public record Round(int value) {
    private static final int MIN_ROUND = 1;

    public Round {
        validate(value);
    }

    private void validate(final int value) {
        if (value < MIN_ROUND) {
            throw new IllegalArgumentException("시도할 횟수는 최소 1번 이상이어야 해요.");
        }
    }
}
