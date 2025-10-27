package racingcar.model.vo;

public class Round {
    private static final int MIN_ROUND = 1;
    private static final int MAX_ROUND = 100;

    private final int value;

    private Round(final int value) {
        this.value = value;
    }

    public static Round of(final int value) {
        validate(value);
        return new Round(value);
    }

    private static void validate(final int value) {
        if (value < MIN_ROUND) {
            throw new IllegalArgumentException("시도할 횟수는 최소 1번 이상이어야 해요.");
        }
        if (value > MAX_ROUND) {
            throw new IllegalArgumentException(String.format("시도할 횟수는 최대 %d번까지 가능해요.", MAX_ROUND));
        }
    }

    public Round decrease() {
        return new Round(value - 1);
    }

    public boolean hasNextRound() {
        return value > 0;
    }

    public int getValue() {
        return value;
    }
}
