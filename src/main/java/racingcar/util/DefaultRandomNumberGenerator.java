package racingcar.util;

import java.util.Random;

public class DefaultRandomNumberGenerator implements RandomNumberGenerator {
    private static final Random random = new Random();
    private static final int RANDOM_BOUND = 10;

    @Override
    public int generate() {
        return random.nextInt(RANDOM_BOUND);
    }
}
