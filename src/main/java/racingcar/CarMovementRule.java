package racingcar;

public class CarMovementRule implements MovementRule {
    private final int threshold;

    public CarMovementRule(int threshold) {
        this.threshold = threshold;
    }

    @Override
    public boolean canMove(int num) {
        return num >= threshold;
    }
}
