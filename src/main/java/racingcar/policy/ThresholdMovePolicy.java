// racingcar/policy/ThresholdMovePolicy.java
package racingcar.policy;

public final class ThresholdMovePolicy implements MovePolicy {
    private final int threshold;

    public ThresholdMovePolicy(int threshold) {
        this.threshold = threshold;
    }

    @Override
    public boolean movable(int number) {
        return number >= threshold;
    }
}

