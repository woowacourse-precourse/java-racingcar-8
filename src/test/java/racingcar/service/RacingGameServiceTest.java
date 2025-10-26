package racingcar.service;

import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.RacingGame;
import racingcar.domain.NameParser;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameServiceTest {

    @Test
    void 입력값으로_자동차_목록이_생성된다() {
        RacingGameService service = new RacingGameService();

        List<Car> cars = service.createCars("pobi,woni,jun");

        assertThat(cars).hasSize(3);
        assertThat(cars.get(0).getName()).isEqualTo("pobi");
    }

    @Test
    void 게임_실행_후_자동차의_위치가_변한다() {
        RacingGameService service = new RacingGameService();

        List<Car> cars = service.createCars("pobi,woni");
        RacingGame game = new RacingGame(cars, 2);
        service.playGame(game);

        boolean anyMoved = cars.stream().anyMatch(car -> car.getPosition() > 0);
        assertThat(anyMoved).isTrue();
    }
}
