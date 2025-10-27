package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class CarsTest {
    @Test
    void 자동차_일급_컬렉션_생성() {
        // given
        List<Car> carList = List.of(
                Car.of(new Name("pobi")),
                Car.of(new Name("woni"))
        );

        // when
        Cars cars = Cars.of(carList);

        // then
        assertThat(cars.getCars()).hasSize(2);
    }
}
