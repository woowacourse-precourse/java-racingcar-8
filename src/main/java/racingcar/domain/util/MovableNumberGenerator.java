package racingcar.domain.util;

public class MovableNumberGenerator implements NumberGenerator{
    private static final int MOVABLE_NUMBER = 4;

    @Override
    public int generate() {
        return MOVABLE_NUMBER;
    }
}
