package racingcar.domain.strategy;

import racingcar.util.RandomSingleNumberGenerator;

public class RandomMoveStrategy implements MoveStrategy {

    private static final int RANDOM_MOVE_THRESHOLD = 4;

    @Override
    public boolean canMove() {
        int number = RandomSingleNumberGenerator.generate();
        return number >= RANDOM_MOVE_THRESHOLD;
    }
}
