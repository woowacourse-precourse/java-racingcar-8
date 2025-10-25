package racingcar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 라운드_테스트() {
        var cars = List.of(new Car("pobi"), new Car("woni"));
        RacingGame game = new RacingGame(cars, 1);

        assertRandomNumberInRangeTest(
                () -> {
                    game.playRound();
                    assertThat(cars.get(0).getMoveCount()).isEqualTo(1);
                    assertThat(cars.get(1).getMoveCount()).isEqualTo(0);
                },
                MOVING_FORWARD, STOP
        );
    }

    @Test
    void 게임_종료_확인() {
        var cars = List.of(new Car("pobi"), new Car("woni"));
        RacingGame game = new RacingGame(cars, 2);

        assertThat(game.isFinished()).isFalse();

        game.playRound();
        assertThat(game.isFinished()).isFalse();

        game.playRound();
        assertThat(game.isFinished()).isTrue();
    }

    @Test
    void 우승자_선정_기능_테스트() {
        var cars = List.of(new Car("pobi"), new Car("woni"));
        RacingGame game = new RacingGame(cars, 2);
        cars.get(0).moveForward();
        cars.get(0).moveForward();
        cars.get(1).moveForward();

        List<Car> winners = game.getWinners();

        assertThat(winners).hasSize(1);
        assertThat(winners.get(0).getName()).isEqualTo("pobi");
    }

    @Test
    void 아무도_전진하지_못했을_때_우승자_선정_테스트() {
        var cars = List.of(new Car("pobi"), new Car("woni"));
        RacingGame game = new RacingGame(cars, 1);

        List<Car> winners = game.getWinners();

        assertThat(winners).hasSize(2);
        assertThat(winners.get(0).getName()).isEqualTo("pobi");
        assertThat(winners.get(1).getName()).isEqualTo("woni");
    }
}