package racingcar.domain.car;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void 자동차_객체_생성() {
        // given
        final String name1 = "pobi";
        final String name2 = "woni";

        // when
        final Car car1 = new Car(name1);
        final Car car2 = new Car(name2, 1);

        // then
        assertThat(car1.getName()).isEqualTo("pobi");
        assertThat(car1.getDistance()).isZero();
        assertThat(car2.getName()).isEqualTo("woni");
        assertThat(car2.getDistance()).isEqualTo(1);
    }

    @Test
    void 자동차_전진() {
        // given
        final Car car = new Car("pobi");

        // when
        car.randomMove(4);

        // then
        assertThat(car.getDistance()).isEqualTo(1);
    }

    @Test
    void 자동차_정지() {
        // given
        final Car car = new Car("pobi", 1);

        // when
        car.randomMove(3);

        // then
        assertThat(car.getDistance()).isEqualTo(1);
    }

    @Test
    void 자동차_이름이_같으면_같은_객체() {
        // given
        final String name = "pobi";

        // when
        final Car car1 = new Car(name);
        final Car car2 = new Car(name, 2);

        // then
        assertThat(car1).hasSameClassAs(car2);
        assertThat(car1.hashCode()).hasSameHashCodeAs(car2.hashCode());
    }

    @Test
    void 자동차_이름과_거리_출력() {
        // given
        final Car car = new Car("pobi", 3);

        // when
        final String display = car.toString();

        // then
        assertThat(display).isEqualTo("pobi : ---");
    }
}