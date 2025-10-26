package racingcar.Model;

import org.junit.jupiter.api.Test;

public class RandomNumberGeneratorTest {
    RandomNumberGenerator generator = new RandomNumberGenerator();

    @Test
    void RandomNumberGenerator_Generate_Range() {
        int min = 0;
        int max = 9;
        for (int i = 0; i < 1000; i++) {
            int randomNumber = generator.generate(min, max);
            assert (randomNumber >= min && randomNumber <= max);
        }
    }
}
