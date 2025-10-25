package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CarFactoryTest {

    private final CarFactory carFactory = new CarFactory();

    @Test
    @DisplayName("입력된 이름 목록을 기반으로 자동차 객체 리스트를 생성한다")
    void 자동차_리스트_생성() {
        // given
        List<String> names = List.of("pobi", "woni", "jun");

        // when
        List<Car> cars = carFactory.createCars(names);

        // then
        assertThat(cars).hasSize(3);
        assertThat(cars.get(0).getName()).isEqualTo("pobi");
        assertThat(cars.get(1).getName()).isEqualTo("woni");
        assertThat(cars.get(2).getName()).isEqualTo("jun");
    }

    @Test
    @DisplayName("생성된 자동차의 초기 위치는 0이어야 한다")
    void 자동차_초기_위치는_0() {
        // given
        List<String> names = List.of("pobi", "woni");

        // when
        List<Car> cars = carFactory.createCars(names);

        // then
        assertThat(cars)
                .allMatch(car -> car.getPosition() == 0);
    }
}
