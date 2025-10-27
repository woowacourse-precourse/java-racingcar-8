package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.RacingGame;

import java.util.Arrays;
import java.util.List;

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

    @Test
    @DisplayName("라운드를 진행하면 자동차들이 이동한다")
    void playRound() {
        // given
        Cars cars = new Cars(Arrays.asList("ysm", "smy", "mys"));
        RacingGame game = new RacingGame(cars, 5);

        // when
        game.playRound();
        List<Car> state = game.getCurrentState();

        // then
        assertThat(state).hasSize(3);
    }

    @Test
    @DisplayName("현재 상태를 조회할 수 있다")
    void getCurrentState() {
        // given
        Cars cars = new Cars(Arrays.asList("ysm", "smy", "mys"));
        RacingGame game = new RacingGame(cars, 3);

        // when
        List<Car> state = game.getCurrentState();

        // then
        assertThat(state).hasSize(3);
    }

    @Test
    @DisplayName("경주 후 우승자를 반환한다")
    void getWinners() {
        // given
        Cars cars = new Cars(Arrays.asList("pobi", "woni"));
        RacingGame game = new RacingGame(cars, 10);

        // when
        for (int i = 0; i < game.getRoundCount(); i++) {
            game.playRound();
        }
        List<String> winners = game.getWinners();

        // then
        assertThat(winners).isNotEmpty();
    }

}
