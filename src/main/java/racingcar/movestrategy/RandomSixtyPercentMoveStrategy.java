package racingcar.movestrategy;

import java.util.Random;

public class RandomSixtyPercentMoveStrategy implements MoveStrategy{
    @Override
    public boolean isMovable() {
        Random random = new Random();
        return random.nextInt(10) >= 4;
    }
}
