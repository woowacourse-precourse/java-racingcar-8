package racingcar.util;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RandomSingleNumberGeneratorTest {

    @Test
    @DisplayName("한자리 난수 생성 테스트")
    void randomNumberGenerateTest() {
        // given
        int normalCount = 0;
        int errorCount = 0;

        // when
        for (int i = 0; i < 1_000_000; i++) {
            int number = RandomSingleNumberGenerator.generate();
            if (0 <= number && number <= 9) {
                normalCount++;
            } else {
                errorCount++;
            }
        }

        // then
        assertThat(normalCount).isEqualTo(1_000_000);
        assertThat(errorCount).isEqualTo(0);
    }
}
