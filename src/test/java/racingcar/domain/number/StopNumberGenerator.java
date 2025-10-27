package racingcar.domain.number;

public class StopNumberGenerator implements NumberGenerator {

    private final int STOP_NUMBER_THRESHHOLD = 3;

    @Override
    public int generateNumber() {
        return this.STOP_NUMBER_THRESHHOLD;
    }
}
