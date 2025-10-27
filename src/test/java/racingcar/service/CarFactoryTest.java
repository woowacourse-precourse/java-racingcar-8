package racingcar.service;

import org.junit.jupiter.api.Test;
import racingcar.model.Car;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CarFactoryTest {

    private final CarFactory factory = new CarFactory();

    @Test
    void Car_객체_생성_테스트() {
        List<String> names = List.of("pobi", "woni", "jun");

        List<Car> cars = factory.createCars(names);

        assertThat(cars).hasSize(3);
        assertThat(cars.get(0).getName()).isEqualTo("pobi");
        assertThat(cars.get(1).getName()).isEqualTo("woni");
        assertThat(cars.get(2).getName()).isEqualTo("jun");
    }

    @Test
    void Car_객체_초기_위치_테스트() {
        List<String> names = List.of("pobi", "woni");
        List<Car> cars = factory.createCars(names);

        assertThat(cars)
                .allMatch(car -> car.getPosition() == 0);
    }

    @Test
    void Car_서로_다른_객체로_생성_테스트() {
        List<String> names = List.of("pobi", "woni", "jun");
        List<Car> cars = factory.createCars(names);

        assertThat(cars.get(0)).isNotSameAs(cars.get(1));
        assertThat(cars.get(1)).isNotSameAs(cars.get(2));
    }
}
