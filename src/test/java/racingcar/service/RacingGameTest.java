package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RacingGameTest {

    @Test
    @DisplayName("시도 횟수가 0 이하면 예외 발생")
    void createGameWithInvalidRoundCount() {
        Cars cars = new Cars("pobi,woni");

        assertThatThrownBy(() -> new RacingGame(cars, 0, () -> true))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상");
    }

    @Test
    @DisplayName("주어진 횟수만큼 경주 진행")
    void playGame() {
        Cars cars = new Cars("pobi,woni");
        RacingGame game = new RacingGame(cars, 3, () -> true);

        List<List<Car>> roundResults = game.play();

        assertThat(roundResults).hasSize(3);
    }

    @Test
    @DisplayName("각 라운드 결과 반환")
    void returnRoundResults() {
        Cars cars = new Cars("pobi,woni");
        RacingGame game = new RacingGame(cars, 2, () -> true);

        List<List<Car>> roundResults = game.play();

        assertThat(roundResults.get(0)).hasSize(2);
        assertThat(roundResults.get(1)).hasSize(2);
    }

    @Test
    @DisplayName("최종 우승자 조회")
    void getWinners() {
        Cars cars = new Cars("pobi,woni");
        RacingGame game = new RacingGame(cars, 3, () -> true);

        game.play();
        List<Car> winners = game.getWinners();

        assertThat(winners).hasSize(2);
    }
}
