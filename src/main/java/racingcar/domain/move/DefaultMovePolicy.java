package racingcar.domain.move;

public class DefaultMovePolicy implements MovePolicy {
    private static final int MOVE_THRESHOLD = 4;
    
    private final NumberGenerator numberGenerator;
    
    public DefaultMovePolicy(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }
    
    @Override
    public boolean shouldMove() {
        int randomValue = numberGenerator.generate();
        return randomValue >= MOVE_THRESHOLD;
    }
}