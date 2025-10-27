package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.MoveStrategy;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingServiceTest {

    private final RacingService service = new RacingService();
    private static final MoveStrategy ALWAYS_MOVE = () -> true;

    private void moveNTimes(Car car, int times) {
        for (int i = 0; i < times; i++) {
            car.move(ALWAYS_MOVE);
        }
    }

    @Test
    @DisplayName("최대 position 기준 단독 우승자 계산")
    void winner_single() {
        //given
        List<Car> cars = service.createCars(List.of("pobi", "woni", "jun"));

        //pobi=3, woni=1, jun=2
        moveNTimes(cars.get(0), 3);
        moveNTimes(cars.get(1), 1);
        moveNTimes(cars.get(2), 2);

        //when
        List<String> winners = service.getWinners(cars);

        //then
        assertThat(winners).containsExactly("pobi");
    }

    @Test
    @DisplayName("최대 position 기준 공동 우승자 계산")
    void winner_tie() {
        //given
        List<Car> cars = service.createCars(List.of("pobi", "woni", "jun"));

        //pobi=3, woni=3, jun=1
        moveNTimes(cars.get(0), 3);
        moveNTimes(cars.get(1), 3);
        moveNTimes(cars.get(2), 1);

        //when
        List<String> winners = service.getWinners(cars);

        //then (원본 순서 유지: pobi, woni)
        assertThat(winners).containsExactly("pobi", "woni");
    }
}