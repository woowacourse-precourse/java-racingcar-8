package racingcar.model.rule;

import racingcar.model.generator.NumberGenerator;

public class RandomMoveRule implements MoveRule {

    private static final int MOVE_CONDITION = 4;

    private final NumberGenerator numberGenerator;

    public RandomMoveRule(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    @Override
    public boolean canMove() {
        return numberGenerator.generate() >= MOVE_CONDITION;
    }
}
