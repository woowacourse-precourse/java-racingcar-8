package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class RacingGameTest {

    @Test
    void 게임_생성_시_자동차_리스트_생성() {
        RacingGame game = new RacingGame(List.of("pobi", "woni", "jun"));

        assertThat(game.getCars()).hasSize(3);
    }

    @Test
    void 라운드_진행_후_자동차_위치_변화() {
        RacingGame game = new RacingGame(List.of("pobi", "woni"));

        game.playRound();

        List<Car> cars = game.getCars();
        assertThat(cars.get(0).getPosition()).isGreaterThanOrEqualTo(0);
        assertThat(cars.get(1).getPosition()).isGreaterThanOrEqualTo(0);
    }

    @Test
    void 여러_라운드_진행() {
        RacingGame game = new RacingGame(List.of("pobi", "woni", "jun"));

        game.playRound();
        game.playRound();
        game.playRound();

        List<Car> cars = game.getCars();
        for (Car car : cars) {
            assertThat(car.getPosition()).isGreaterThanOrEqualTo(0);
        }
    }

    @Test
    void 우승자_찾기_단독() {
        RacingGame game = new RacingGame(List.of("pobi"));

        game.playRound();
        List<String> winners = game.getWinners();

        assertThat(winners).hasSize(1);
        assertThat(winners).contains("pobi");
    }

    @Test
    void 우승자_찾기_공동() {
        RacingGame game = new RacingGame(List.of("pobi", "woni", "jun"));

        List<String> winners = game.getWinners();

        assertThat(winners).isNotEmpty();
    }
}