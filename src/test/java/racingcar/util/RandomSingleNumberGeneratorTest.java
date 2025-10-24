package racingcar.util;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;

class RandomSingleNumberGeneratorTest {

    @RepeatedTest(100)
    @DisplayName("한자리 난수 생성 테스트")
    void randomNumberGenerateTest() {
        // given
        // when
        int number = RandomSingleNumberGenerator.generate();

        // then
        assertThat(number).isBetween(0, 9);
    }
}