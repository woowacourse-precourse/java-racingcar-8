package racingcar.service;

import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.RacingGame;
import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;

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

        assertRandomNumberInRangeTest(
                () -> {
                    game.playRound();
                    boolean anyMoved = cars.stream().anyMatch(car -> car.getPosition() > 0);
                    assertThat(anyMoved).isTrue();
                },
                4, 3 // 1번째 자동차는 이동(4), 2번째는 정지(3)
        );
    }

    @Test
    void 우승자_이름이_정상적으로_반환된다() {
        RacingGameService service = new RacingGameService();

        // 자동차 생성
        List<Car> cars = service.createCars("pobi,woni");

        // 직접 position 조작해서 우승자 확정 (랜덤성 제거)
        cars.get(0).move(4); // pobi 전진
        cars.get(1).move(2); // woni 멈춤

        RacingGame game = new RacingGame(cars, 1);
        List<String> winners = service.getWinners(game);

        assertThat(winners).containsExactly("pobi");
    }
}
