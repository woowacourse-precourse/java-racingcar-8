package racingcar.domain.racing;

public class RacingRound {

    private static final int MIN_RACING_ROUND = 1;

    private final Integer value;

    public RacingRound(final Integer value) {
        validate(value);

        this.value = value;
    }

    private void validate(final Integer value) {
        if (value < MIN_RACING_ROUND) {
            throw new IllegalArgumentException("레이싱 라운드가 1보다 작을 수 없습니다.");
        }
    }

    public Integer getValue() {
        return value;
    }
}
