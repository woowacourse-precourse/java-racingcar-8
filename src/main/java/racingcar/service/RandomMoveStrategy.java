package racingcar.service;

public class RandomMoveStrategy implements MoveStrategy{

    private final NumberGenerator numberGenerator;
    private final int LEAST_MOVE_NUMBER = 4;

    public RandomMoveStrategy(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public boolean canMove() {
        int randomNumber = numberGenerator.generate();
        return randomNumber >= LEAST_MOVE_NUMBER;
    }
}
