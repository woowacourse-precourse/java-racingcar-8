package racingcar.domain.game;

public class MoveRule {
    private final int threshold;

    private MoveRule(int threshold) {
        this.threshold = threshold;
    }

    public boolean canMove(int randomValue) {
        return randomValue >= threshold;
    }

    public static MoveRule ofDefault() {
        MoveRule moveRule = new MoveRule(4);

        return moveRule;
    }

    public static MoveRule of(int threshold) {
        MoveRule moveRule = new MoveRule(threshold);

        return moveRule;
    }
}