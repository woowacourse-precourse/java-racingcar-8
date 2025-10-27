package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.generator.NumberGenerator;
import racingcar.model.generator.RandomNumberGenerator;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class RandomNumberGeneratorTest {

    private static final int LOWER_BOUND = 0;
    private static final int UPPER_BOUND = 9;

    @Test
    @DisplayName("랜덤 숫자가 범위 안에 있는지 확인")
    void generateRandomNumberInRange() {
        NumberGenerator generator = new RandomNumberGenerator();

        int value = generator.generate();
        assertThat(value).isBetween(LOWER_BOUND, UPPER_BOUND);
    }
}
