package racingcar.domain;


import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import racingcar.domain.util.MovableNumberGenerator;
import racingcar.domain.util.NotMovableNumberGenerator;
import racingcar.domain.util.RandomNumberGenerator;

public class CarTest {
    @Test
    void CarName과_Distance_가_같으면_같은_객체로_처리한다() {
        CarName carName = CarName.from("KIA");
        Distance distance = Distance.from(0);
        Car car = Car.create(carName, distance, new RandomNumberGenerator());

        assertThat(car).isEqualTo(Car.create(carName, distance, new RandomNumberGenerator()));
    }

    @Test
    void 생성된_숫자가_3_이하면_Distance가_증가하지_않는다() {
        CarName carName = CarName.from("KIA");
        Distance distance = Distance.from(0);
        Car car = Car.create(carName, distance, new NotMovableNumberGenerator());

        car.move();

        assertThat(car).isEqualTo(Car.create(carName, distance, new RandomNumberGenerator()));
    }

    @Test
    void 생성된_숫자가_4_이상이면_Distance가_1씩_증가한다() {
        CarName carName = CarName.from("KIA");
        Distance distance = Distance.from(0);
        Car car = Car.create(carName, distance, new MovableNumberGenerator());

        car.move();

        Distance moveDistance = Distance.from(1);
        assertThat(car).isEqualTo(Car.create(carName, moveDistance, new RandomNumberGenerator()));
    }
}
