package racingcar.service;

public class MoveStrategy {

    private final NumberGenerator numberGenerator;
    private final int LEAST_MOVE_NUMBER = 4;

    public MoveStrategy(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public boolean canMove() {
        int randomNumber = numberGenerator.generate();
        return randomNumber >= LEAST_MOVE_NUMBER;
    }

}
