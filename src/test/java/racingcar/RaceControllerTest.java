package racingcar;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class RaceControllerTest {

    @Test
    void 경주횟수_없을때_예외_테스트() {
        // given
        String carNames = "pobi,woni";
        int raceReps = 0;

        // when, then
        assertThatThrownBy(() -> new RaceController(carNames, raceReps)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차_이름길이_예외_테스트() {
        // given
        String carNames = "pobi,javajigi";
        int raceReps = 3;

        // when, then
        assertThatThrownBy(() -> new RaceController(carNames, raceReps)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차_이름_공백_예외_테스트() {
        // given
        String carNames = "pobi, ";
        int raceReps = 3;

        // when, then
        assertThatThrownBy(() -> new RaceController(carNames, raceReps)).isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void 자동차_이름_없을때_예외_테스트(String carNames) {
        // given
        int raceReps = 3;

        // when, then
        assertThatThrownBy(() -> new RaceController(carNames, raceReps)).isInstanceOf(IllegalArgumentException.class);
    }
}
