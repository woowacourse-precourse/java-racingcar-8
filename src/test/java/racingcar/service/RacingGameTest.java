package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class RacingGameTest {

    @Test
    @DisplayName("자동차 경주 게임 실행 시 예외 없이 진행된다")
    void 자동차_경주_게임_정상_진행() {
        // given
        List<Car> cars = List.of(new Car("pobi"), new Car("woni"), new Car("jun"));
        RacingGame game = new RacingGame();

        // when & then
        // 예외가 발생하지 않고 정상적으로 동작해야 함
        assertDoesNotThrow(() -> game.play(cars, 5));
    }

    @Test
    @DisplayName("자동차 경주 실행 후 각 자동차의 위치는 0 이상이어야 한다")
    void 자동차_위치는_0_이상이어야_한다() {
        // given
        List<Car> cars = List.of(new Car("pobi"), new Car("woni"));
        RacingGame game = new RacingGame();

        // when
        game.play(cars, 3);

        // then
        assertThat(cars.get(0).getPosition()).isGreaterThanOrEqualTo(0);
        assertThat(cars.get(1).getPosition()).isGreaterThanOrEqualTo(0);
    }

    @Test
    @DisplayName("시도 횟수가 0일 경우 자동차의 위치는 변하지 않는다")
    void 시도횟수가_0이면_자동차_움직이지_않음() {
        // given
        List<Car> cars = List.of(new Car("pobi"), new Car("woni"));
        RacingGame game = new RacingGame();

        // when
        game.play(cars, 0);

        // then
        assertThat(cars.get(0).getPosition()).isEqualTo(0);
        assertThat(cars.get(1).getPosition()).isEqualTo(0);
    }
}
