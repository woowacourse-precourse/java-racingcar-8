package racingcar.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;

class CarServiceTest {
    private final CarService carService = new CarService();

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

}