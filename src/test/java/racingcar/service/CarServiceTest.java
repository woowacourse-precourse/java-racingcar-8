package racingcar.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.view.ConsoleOutput;

class CarServiceTest {
    private final CarService carService = new CarService(new ConsoleOutput());

    @Test
    @DisplayName("자동차 이름이 쉼표(,)를 기준으로 나뉜다.")
    void split_car_name() {
        // given
        String input = "pobi,wonni,jun";

        // when
        List<Car> cars = carService.makeCarList(input);

        // then
        assertThat(cars.get(0).getName()).isEqualTo("pobi");
        assertThat(cars.get(1).getName()).isEqualTo("wonni");
        assertThat(cars.get(2).getName()).isEqualTo("jun");
    }

    @Test
    @DisplayName("우승자는 전진 횟수가 가장 많은 자동차이다.")
    void max_dist_is_winner() {
        // given
        List<Car> cars = new ArrayList<>();
        cars.add(new Car("pobi", 1));
        cars.add(new Car("wonni", 4));
        cars.add(new Car("jun", 2));

        // when
        List<String> winners = carService.findWinner(cars);

        // then
        assertThat(winners.getFirst()).isEqualTo("wonni");
    }

    @Test
    @DisplayName("전진 횟수가 가장 많은 자동차가 2개 이상인 경우 모두 우승자이다.")
    void winner_is_more_than_two() {
        // given
        List<Car> cars = new ArrayList<>();
        cars.add(new Car("pobi", 1));
        cars.add(new Car("wonni", 4));
        cars.add(new Car("jun", 4));

        // when
        List<String> winners = carService.findWinner(cars);

        // then
        assertThat(winners.contains("pobi")).isFalse();
        assertThat(winners.contains("wonni")).isTrue();
        assertThat(winners.contains("jun")).isTrue();
    }
}