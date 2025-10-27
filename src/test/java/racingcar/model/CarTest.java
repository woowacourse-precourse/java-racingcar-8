package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import racingcar.model.vo.Name;
import racingcar.model.vo.Position;

class CarTest {
    @Test
    void 자동차_생성() {
        // given
        Name name = new Name("pobi");

        // when
        Car car = Car.of(name);

        // then
        assertThat(car.getName()).isEqualTo(name);
        assertThat(car.getName().value()).isEqualTo("pobi");
    }

    @Test
    void 자동차_초기_위치는_0() {
        // given
        Name name = new Name("pobi");

        // when
        Car car = Car.of(name);

        // then
        assertThat(car.getPosition().value()).isZero();
    }

    @Test
    void 자동차_전진_가능한_경우() {
        // given
        Name name = new Name("pobi");
        Car car = Car.of(name);

        // when
        car.move(() -> true);

        // then
        assertThat(car.getPosition().value()).isEqualTo(1);
    }

    @Test
    void 자동차_전진_불가능한_경우() {
        // given
        Name name = new Name("pobi");
        Car car = Car.of(name);

        // when
        car.move(() -> false);

        // then
        assertThat(car.getPosition().value()).isZero();
    }

    @Test
    void 자동차가_특정_위치의_존재할_경우() {
        // given
        Name name1 = new Name("pobi");
        Car car = Car.of(name1);

        // expected
        assertThat(car.isPositionAt(new Position(0)))
                .isTrue();
    }
}
