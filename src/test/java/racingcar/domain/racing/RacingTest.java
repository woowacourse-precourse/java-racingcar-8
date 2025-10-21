package racingcar.domain.racing;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.domain.car.Car;
import racingcar.domain.car.Cars;

class RacingTest {

    @Test
    void 레이싱_객체_생성() {
        // given
        final Car car1 = new Car("pobi");
        final Car car2 = new Car("woni");
        final Car car3 = new Car("jun");
        final Cars cars = new Cars(List.of(car1, car2, car3));

        // when
        final Racing racing = new Racing(cars, 5);

        // then
        assertThat(racing.getCars().getValue()).hasSize(3);
        assertThat(racing.getRacingRound()).isEqualTo(5);
    }

    @Test
    void 라운드별_레이싱_결과_출력() {
        // given
        final Car car1 = new Car("pobi");
        final Car car2 = new Car("woni");
        final Car car3 = new Car("jun");
        final Cars cars = new Cars(List.of(car1, car2, car3));
        final Racing racing = new Racing(cars, 5);

        // when & then
        racing.printRoundResult();
    }

    @Test
    void 레이싱_최종_우승자_한명() {
        // given
        final Car car1 = new Car("pobi", 3);
        final Car car2 = new Car("woni");
        final Car car3 = new Car("jun");
        final Cars cars = new Cars(List.of(car1, car2, car3));
        final Racing racing = new Racing(cars, 5);

        // when
        final List<Car> winners = racing.getWinners();

        // then
        assertThat(winners).hasSize(1);
        assertThat(winners.getFirst()).isEqualTo(car1);
    }

    @Test
    void 레이싱_최종_우승자_여러명() {
        // given
        final Car car1 = new Car("pobi", 3);
        final Car car2 = new Car("woni", 3);
        final Car car3 = new Car("jun");
        final Cars cars = new Cars(List.of(car1, car2, car3));
        final Racing racing = new Racing(cars, 5);

        // when
        final List<Car> winners = racing.getWinners();

        // then
        assertThat(winners).hasSize(2);
        assertThat(winners.getFirst()).isEqualTo(car1);
        assertThat(winners.getLast()).isEqualTo(car2);
    }
}