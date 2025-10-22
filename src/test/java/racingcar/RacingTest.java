package racingcar;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import racingcar.model.Car;
import racingcar.model.Racing;

public class RacingTest {

    @Test
    void 한_라운드_테스트() {
        List<Car> cars = List.of(
                new Car("pobi", 1),
                new Car("woni", 2)
        );
        Racing racing = new Racing(cars, 1);

        Racing result = racing.playRound();
        List<Car> resultCars = result.getCars();

        // 각 자동차의 이동 횟수는 이전과 같거나 1 증가
        assertThat(resultCars.get(0).getMoveCount()).isBetween(1, 2);
        assertThat(resultCars.get(1).getMoveCount()).isBetween(2, 3);
    }

    @Test
    void 전체_라운드_테스트() {
        Racing racing = Racing.fromInput("pobi,woni,jun", "5");

        for (int i = 0; i < racing.getRoundCount(); i++) {
            racing = racing.playRound();
        }
        List<Car> cars = racing.getCars();
        // 5라운드 진행 후 각 자동차의 이동 횟수는 0~5 사이
        assertThat(cars).allSatisfy(car ->
                assertThat(car.getMoveCount()).isBetween(0, 5)
        );
    }

    @Test
    void 우승자_반환_테스트() {
        List<Car> cars = List.of(
                new Car("pobi", 5),
                new Car("woni", 3),
                new Car("jun", 5)
        );
        Racing racing = new Racing(cars, 5);
        List<Car> winners = racing.getWinners();

        assertThat(winners).hasSize(2);
        assertThat(winners).containsExactlyInAnyOrder(cars.get(0), cars.get(2));
    }
}
