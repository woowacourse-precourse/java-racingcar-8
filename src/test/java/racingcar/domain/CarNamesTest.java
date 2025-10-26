package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.domain.util.MovableNumberGenerator;

public class CarNamesTest {

    @Test
    void 중복된_이름이_있으면_예외를_던진다() {
        CarName name1 = CarName.from("KIA");
        CarName name2 = CarName.from("KIA");

        assertThatThrownBy(() -> CarNames.of(List.of(name1, name2)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("이름은 중복될 수 없습니다");
    }

    @Test
    void 이름으로_자동차들을_만들어_반환한다() {
        CarName name1 = CarName.from("KIA");
        CarName name2 = CarName.from("FORD");
        CarName name3 = CarName.from("AUDI");
        Distance distance = Distance.from(0);

        CarNames carNames = CarNames.of(List.of(name1, name2, name3));
        Cars cars = CarNames.createCars();

        Car car1 = Car.create(name1, distance, new MovableNumberGenerator());
        Car car2 = Car.create(name2, distance, new MovableNumberGenerator());
        Car car3 = Car.create(name3, distance, new MovableNumberGenerator());
        List<Car> carList = List.of(car1, car2, car3);
        assertThat(cars).isEqualTo(Cars.of(carList));
    }

}
