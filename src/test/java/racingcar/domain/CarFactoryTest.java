package racingcar.domain;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

public class CarFactoryTest {
    @Test
    void createCars_이름목록으로_자동차_생성() {
        List<String> carNames = List.of("pobi", "crong", "honux");

        List<Car> cars = CarFactory.createCars(carNames);

        assertThat(cars).hasSize(3);
        assertThat(cars.get(0).getName()).isEqualTo("pobi");
        assertThat(cars.get(1).getName()).isEqualTo("crong");
        assertThat(cars.get(2).getName()).isEqualTo("honux");
    }

    @Test
    void createCars_빈_리스트일때_빈_자동차목록_반환() {
        List<String> carNames = List.of();

        List<Car> cars = CarFactory.createCars(carNames);

        assertThat(cars).isEmpty();
    }

    @Test
    void createCars_한개_이름일때_한개_자동차_생성() {
        List<String> carNames = List.of("pobi");

        List<Car> cars = CarFactory.createCars(carNames);

        assertThat(cars).hasSize(1);
        assertThat(cars.get(0).getName()).isEqualTo("pobi");
    }

    @Test
    void createCars_생성된_자동차_초기_position은_0() {
        List<String> carNames = List.of("pobi", "crong");

        List<Car> cars = CarFactory.createCars(carNames);

        assertThat(cars.get(0).getPosition()).isEqualTo(0);
        assertThat(cars.get(1).getPosition()).isEqualTo(0);
    }
}

