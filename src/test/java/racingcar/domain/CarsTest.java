package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CarsTest {

    @DisplayName("자동차 이름 목록으로 여러 자동차를 생성한다")
    @Test
    void createCarsWithNames() {
        List<String> carNames = Arrays.asList("pobi", "woni", "jun");

        Cars cars = new Cars(carNames);

        assertThat(cars.getCars()).hasSize(3);
    }

    @DisplayName("생성된 자동차들은 입력한 이름을 가진다")
    @Test
    void carsHaveInputNames() {
        List<String> carNames = Arrays.asList("pobi", "woni");

        Cars cars = new Cars(carNames);
        List<Car> carList = cars.getCars();

        assertThat(carList.get(0).getName()).isEqualTo("pobi");
        assertThat(carList.get(1).getName()).isEqualTo("woni");
    }
}

