package racingcar.Model;

import org.junit.jupiter.api.Test;

public class RandomNumberGeneratorTest {
    RandomNumberGenerator generator = new RandomNumberGenerator();

    @Test
    void RandomNumberGenerator_Generate_Range() {
        int min = 0;
        int max = 9;
        for (int i = 0; i < 1000; i++) {
            int randomNumber = generator.generate();
            assert (randomNumber >= min && randomNumber <= max);
        }
    }

    @Test
    void RandomNumberGenerator_generateMultipleTest() {
        int count = 100;
        for (int i = 0; i < 10; i++) {
            var randomNumbers = generator.generateMultiple(count);
            assert (randomNumbers.size() == count);
            for (var number : randomNumbers) {
                assert (number >= 0 && number <= 9);
            }
        }
    }
}
