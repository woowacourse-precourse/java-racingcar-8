package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.RacingCars;
import racingcar.global.exception.UserInputException;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RacingCarsTest {

    @Test
    @DisplayName("자동차 경주에 이름이 같은 자동차가 중복해서 참여할 경우, 예외가 발생한다.")
    void duplicatedRacingCars() {
        // given
        Car car1 = new Car("pobi");
        Car car2 = new Car("pobi");
        Car car3 = new Car("brown");
        List<Car> cars = List.of(car1, car2, car3);

        // when, then
        assertThrows(UserInputException.class, () -> new RacingCars(cars));
    }

    @Test
    @DisplayName("자동차 경주 참여자가 2명 미만인 경우, 예외가 발생한다.")
    void racingCarsNotOver2() {
        // given
        List<Car> cars1 = List.of(); // 참여자 0명인 경우
        List<Car> cars2 = List.of(new Car("pobi")); // 참여자 1명인 경우

        // when, then
        assertThrows(UserInputException.class, () -> new RacingCars(cars1));
        assertThrows(UserInputException.class, () -> new RacingCars(cars2));
    }

    @Test
    @DisplayName("자동차들 중에서 주행거리가 가장 긴 자동차를 찾는다.")
    void findMaxMileageCar() {
        // given
        Car car1 = new Car("pobi", 10);
        Car car2 = new Car("jun", 9);
        Car car3 = new Car("rumi", 8);
        Car car4 = new Car("nana", 10);
        List<Car> cars1 = List.of(car1, car2, car3);
        List<Car> cars2 = List.of(car1, car2, car3, car4);
        RacingCars racingCars1 = new RacingCars(cars1); // 최대 주행거리 자동차가 1대인 경우
        RacingCars racingCars2 = new RacingCars(cars2); // 최대 주행거리 자동차가 1대 이상인 경우

        // when
        Car maxMileageCar1 = racingCars1.findMaxMileageCar();
        Car maxMileageCar2 = racingCars2.findMaxMileageCar();

        // then
        assertThat(maxMileageCar1).isEqualTo(car1);
        assertThat(maxMileageCar2).isEqualTo(car1); // 최대 주행거리를 가지는 차가 2대 이상인 경우, 리스트 순서대로 반환한다.
    }

    @Test
    @DisplayName("특정 자동차와 주행거리가 같은 모든 자동차를 찾는다.")
    void findSameMileageCar() {
        // given
        Car car1 = new Car("pobi", 10);
        Car car2 = new Car("jun", 1);
        Car car3 = new Car("uno", 7);
        Car car4 = new Car("nami", 10);
        RacingCars racingCars = new RacingCars(List.of(car1, car2, car3, car4));

        // when
        List<Car> sameMileageCars = racingCars.findSameMileageCar(car1);

        // then
        assertThat(sameMileageCars).containsExactly(car1, car4);
    }
}
