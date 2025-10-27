package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.IntStream;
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

    @Test
    void 자동차가_2대_미만이면_예외_발생() {
        // given
        List<Car> carList = List.of(
                Car.of(new Name("pobi"))
        );

        // expected
        assertThatThrownBy(() -> Cars.of(carList))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("경주를 하기 위해서는 자동차가 최소 2대 이상 있어야해요.");
    }

    @Test
    void 자동차가_10대를_초과하면_예외_발생() {
        // given
        List<Car> carList = IntStream.rangeClosed(1, 11)
                .mapToObj(i -> Car.of(new Name("car" + i)))
                .toList();

        // expected
        assertThatThrownBy(() -> Cars.of(carList))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차는 최대 10대까지 생성할 수 있어요.");
    }
}
