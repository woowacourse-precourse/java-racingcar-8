package racingcar;

public class RandomMovingRule implements MovingRule {

    private RandomMovingRule() {
    }

    public static RandomMovingRule create() {
        return new RandomMovingRule();
    }

    @Override
    public boolean movable() {
        return false;
    }
}
