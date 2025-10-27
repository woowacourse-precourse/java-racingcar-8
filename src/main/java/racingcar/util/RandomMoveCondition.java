package racingcar.util;

public class RandomMoveCondition implements MoveCondition {
    private static final int MOVE_THRESHOLD = 4;
    private final RandomNumberGenerator randomNumberGenerator;

    public RandomMoveCondition(RandomNumberGenerator randomNumberGenerator) {
        this.randomNumberGenerator = randomNumberGenerator;
    }

    @Override
    public boolean canMove() {
        return randomNumberGenerator.generate() >= MOVE_THRESHOLD;
    }
}
