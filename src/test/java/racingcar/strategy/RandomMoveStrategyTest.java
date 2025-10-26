package racingcar.strategy;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class RandomMoveStrategyTest {
    @Test
    void generateRandomNumber_0에서_9사이_값_반환() {
        RandomMoveStrategy strategy = new RandomMoveStrategy();

        for (int i = 0; i < 10; i++) {
            int randomNumber = strategy.generateRandomNumber();
            assertThat(randomNumber).isBetween(0, 9);
        }
    }
}

