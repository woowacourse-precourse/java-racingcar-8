package racingcar.service.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RandomGeneratorTest {
    @Test
    @DisplayName("0~9 사이 랜덤 숫자를 반환한다")
    void getRandomNumber() {
        // given
        int random = RandomGenerator.generate();

        // then
        assertTrue(random >= 0 && random <= 9);
    }

    @Test
    @DisplayName("랜덤 숫자가 0~9 범위를 벗어나면 실패해야 한다")
    void getRandomNumber_OutOfRange() {
        // given
        int random = RandomGenerator.generate();

        // then
        assertFalse(random < 0 || random > 9);
    }
}