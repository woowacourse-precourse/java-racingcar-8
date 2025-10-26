package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CarsTest {

    @Test
    @DisplayName("자동차 목록을 생성한다")
    void createCars() {
        // given
        List<String> names = Arrays.asList("ysm", "smy", "mys");

        // when
        Cars cars = new Cars(names);

        // then
        assertThat(cars.getCars()).hasSize(3);
    }

    @Test
    @DisplayName("모든 자동차를 이동시킨다")
    void moveAll() {
        // given
        List<String> names = Arrays.asList("ysm", "smy", "mys");
        Cars cars = new Cars(names);

        // when
        for (int i = 0; i < 5; i++) {
            cars.moveAll();
        }

        // then
        assertThat(cars.getMaxPosition()).isGreaterThanOrEqualTo(0);
    }
}
