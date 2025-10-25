package racingcar.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {
    @Test
    void 주어진_횟수만큼_자동차가_이동() {
        Car car = new Car("pobi");
        Cars cars = new Cars(List.of(car));

        cars.repeatRace(3);

        assertThat(car.position()).isEqualTo(3);
    }

    @Test
    void 랜덤값이_4_이상이면_전진() {
        Car car = new Car("pobi");
        car.move(4);
        assertThat(car.position()).isEqualTo(1);
    }

    @Test
    void 랜덤값이_3_이하면_멈춤() {
        Car car = new Car("pobi");
        car.move(3);
        assertThat(car.position()).isEqualTo(0);
    }
}
