package racingcar.racinggame.predicate;

public class BooleanPredicate implements MovePredicate {
    private final boolean condition;

    public BooleanPredicate(boolean condition) {
        this.condition = condition;
    }

    @Override
    public boolean canMove() {
        return condition;
    }

}
