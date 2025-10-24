package racingcar.racinggame.predicate;

import racingcar.racinggame.generator.ValueGenerator;

public class ThresholdMovePredicateFactory implements MovePredicateFactory {

    private final long threshold;
    private final ValueGenerator valueGenerator;

    public ThresholdMovePredicateFactory(long threshold, ValueGenerator valueGenerator) {
        this.threshold = threshold;
        this.valueGenerator = valueGenerator;
    }

    @Override
    public MovePredicate createPredicate() {
        return new ThresholdMovePredicate(valueGenerator.generate(), threshold);
    }
}
