package racingcar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {

    @Test
    void 자동차_여러_대로_경주를_생성한다() {
        // given
        List<String> carNames = List.of("pobi", "woni", "jun");

        // when
        RacingGame game = new RacingGame(carNames);

        // then
        assertThat(game.getCars()).hasSize(3);
    }

    @Test
    void 모든_자동차가_1회_이동을_시도한다() {
        // given
        List<String> carNames = List.of("pobi", "woni");
        RacingGame game = new RacingGame(carNames);

        // when
        game.playRound();

        // then
        // 각 자동차가 이동했거나 멈췄음 (위치는 0 또는 1)
        List<Car> cars = game.getCars();
        assertThat(cars.get(0).getPosition()).isBetween(0, 1);
        assertThat(cars.get(1).getPosition()).isBetween(0, 1);
    }

    @Test
    void 주어진_횟수만큼_경주를_반복한다() {
        // given
        List<String> carNames = List.of("pobi", "woni");
        RacingGame game = new RacingGame(carNames);

        // when
        game.play(3);

        // then
        // 3회 이동 후 각 자동차의 위치는 0~3 사이
        List<Car> cars = game.getCars();
        assertThat(cars.get(0).getPosition()).isBetween(0, 3);
        assertThat(cars.get(1).getPosition()).isBetween(0, 3);
    }
}

