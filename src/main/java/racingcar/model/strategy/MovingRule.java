package racingcar.model.strategy;

@FunctionalInterface
public interface MovingRule {
    boolean movable();
}
