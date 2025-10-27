package racingcar.domain.number;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RandomNumberGeneratorTest {

    @Test
    void generateNumber() {
        NumberGenerator numberGenerator = new RandomNumberGenerator();

        int result = numberGenerator.generateNumber();

        assertThat(result).isBetween(0, 9);
    }

}