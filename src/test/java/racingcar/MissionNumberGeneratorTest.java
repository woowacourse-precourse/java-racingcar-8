package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import racingcar.domain.generator.MissionNumberGenerator;
import racingcar.domain.generator.NumberGenerator;

import static org.assertj.core.api.Assertions.*;

class MissionNumberGeneratorTest {

    @RepeatedTest(100)
    @DisplayName("0 이상 9 이하의 난수를 반환한다")
    void shouldGenerateNumberWithinRange() {
        NumberGenerator generator = new MissionNumberGenerator();

        int number = generator.next();

        assertThat(number)
                .as("난수는 항상 0~9 사이여야 함")
                .isBetween(0, 9);
    }
}
