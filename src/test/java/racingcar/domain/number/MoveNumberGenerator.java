package racingcar.domain.number;

public class MoveNumberGenerator implements NumberGenerator {

    private final int MOVE_NUMBER_THRESHHOLD = 4;

    @Override
    public int generateNumber() {
        return this.MOVE_NUMBER_THRESHHOLD;
    }
}
