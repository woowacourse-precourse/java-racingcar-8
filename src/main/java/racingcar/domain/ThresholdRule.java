package racingcar.domain;

public class ThresholdRule implements Rule {
    // Constants

    // Fields
    private final int thresholdInclusive;

    // Public constructor
    public ThresholdRule(int thresholdInclusive) {
        this.thresholdInclusive = thresholdInclusive;
    }

    // Public methods
    @Override
    public boolean isSatisfiedBy(int randomNumber) {
        return randomNumber >= thresholdInclusive;
    }
}