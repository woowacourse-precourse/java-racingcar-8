package racingcar.model;

import racingcar.util.RandomNumberGenerator;

public class RandomNumberMoveStrategy implements MoveStrategy {

    public static final int MOVEABLE_NUMBER_CONDITION = 4;

    @Override
    public boolean movable() {
        return RandomNumberGenerator.generateRandomNumber() >= MOVEABLE_NUMBER_CONDITION;
    }
}
