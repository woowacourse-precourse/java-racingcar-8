package racingcar.strategy;

public interface MoveStrategy {
    int generateRandomNumber();

    default boolean shouldMove(int randomValue) {
        return randomValue >= 4;
    }
}

