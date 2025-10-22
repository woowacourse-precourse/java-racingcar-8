package racingcar.policy.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RandomNumberGeneratorTest {

    @Test
    @DisplayName("0 이상 9 이하의 난수를 생성한다.")
    void should_generate_number_between_0_and_9() {
        RandomNumberGenerator rng = new RandomNumberGenerator();
        int number = rng.next();
        assertTrue(number >= 0 && number <= 9, "Generated number is out of bounds: " + number);
    }
}
