package racingcar.race;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import racingcar.domain.support.MissionUtilsNumberGenerator;

import static org.assertj.core.api.Assertions.*;

class MissionUtilsNumberGeneratorTest {

    @RepeatedTest(100)
    @DisplayName("난수는 항상 0 이상 9 이하이다")
    void generate() {
        MissionUtilsNumberGenerator generator = new MissionUtilsNumberGenerator();
        int number = generator.nextInt0to9();
        assertThat(number).isBetween(0, 9);
    }
}