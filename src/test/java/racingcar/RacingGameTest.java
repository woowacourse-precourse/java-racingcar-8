package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Cars;
import racingcar.domain.RacingGame;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {

    @Test
    @DisplayName("경주 게임을 생성한다")
    void createRacingGame() {
        // given
        Cars cars = new Cars(Arrays.asList("ysm", "smy", "mys"));
        int roundCount = 5;

        // when
        RacingGame game = new RacingGame(cars, roundCount);

        // then
        assertThat(game).isNotNull();
    }
}
