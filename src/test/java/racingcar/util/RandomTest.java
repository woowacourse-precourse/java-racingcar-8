package racingcar.util;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class RandomTest {
    @Test
    void 랜덤_수_생성_성공_테스트() {
        assertThat(Random.getRandomNumber()).isBetween(0,9);
    }
}
