package racingcar.domain.car;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class CarsTest {

    @Test
    void 자동차_목록_객체_생성() {
        // given
        final Car car1 = new Car("pobi");
        final Car car2 = new Car("woni", 3);
        final Car car3 = new Car("jun", 2);

        // when
        final Cars cars = new Cars(List.of(car1, car2, car3));

        // then
        assertThat(cars.getValue()).hasSize(3);
        assertThat(cars.getValue().getFirst()).hasSameClassAs(car1);
        assertThat(cars.getValue().getLast()).hasSameClassAs(car3);
    }

    @Test
    void 자동차_목록_이름과_거리_출력() {
        // given
        final Car car1 = new Car("pobi");
        final Car car2 = new Car("woni", 3);
        final Car car3 = new Car("jun", 2);
        final Cars cars = new Cars(List.of(car1, car2, car3));

        // when & then
        cars.print();
    }

    @Test
    void 예외_자동차_목록이_빈_값일_경우() {
        // given
        final List<Car> cars = List.of();

        // when & then
        assertThatThrownBy(() -> new Cars(cars))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 목록이 빈 값일 수 없습니다.");
    }

    @Test
    void 예외_자동차_이름이_중복되는_경우() {
        // given
        final Car car1 = new Car("pobi");
        final Car car2 = new Car("pobi", 3);
        final List<Car> cars = List.of(car1, car2);

        // when & then
        assertThatThrownBy(() -> new Cars(cars))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("중복된 자동차 이름이 존재합니다.");
    }
}