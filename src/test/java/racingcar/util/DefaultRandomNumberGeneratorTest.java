package racingcar.util;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DefaultRandomNumberGeneratorTest {

    private final DefaultRandomNumberGenerator randomNumberGenerator = new DefaultRandomNumberGenerator();

    @Test
    @DisplayName("랜덤 숫자는 0 이상 9이하의 값이어야 한다.")
    void generateRandomNumberTest() {
        // when
        int number = randomNumberGenerator.generate();

        // then
        assertThat(number)
                .as("생성된 숫자가 0 이상 9 이하인지 검증")
                .isBetween(0, 9);

    }
}
