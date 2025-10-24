package racingcar.racinggame.predicate;

public class ThresholdMovePredicate implements MovePredicate {
    private final Long value;
    private final Long threshold;

    public ThresholdMovePredicate(Long value, Long threshold) {
        this.value = value;
        this.threshold = threshold;
    }

    @Override
    public boolean canMove() {
        return value >= threshold;
    }
}
