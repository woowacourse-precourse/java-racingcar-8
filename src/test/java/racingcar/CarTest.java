package racingcar;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    void 자동차를_생성한다() {
        // given & when
        Car car = new Car("pobi");

        // then
        assertThat(car.getName()).isEqualTo("pobi");
    }

    @Test
    void 자동차의_초기_위치는_0이다() {
        // given
        Car car = new Car("pobi");

        // when & then
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void 전진_조건이_충족되면_자동차가_전진한다() {
        // given
        Car car = new Car("pobi");

        // when
        car.move(4);

        // then
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 전진_조건이_충족되지_않으면_자동차가_멈춘다() {
        // given
        Car car = new Car("pobi");

        // when
        car.move(3);

        // then
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void 자동차가_여러_번_전진할_수_있다() {
        // given
        Car car = new Car("pobi");

        // when
        car.move(4);
        car.move(5);
        car.move(9);

        // then
        assertThat(car.getPosition()).isEqualTo(3);
    }

    @Test
    void 전진과_멈춤을_반복할_수_있다() {
        // given
        Car car = new Car("pobi");

        // when
        car.move(4); // 전진
        car.move(3); // 멈춤
        car.move(5); // 전진

        // then
        assertThat(car.getPosition()).isEqualTo(2);
    }
}

