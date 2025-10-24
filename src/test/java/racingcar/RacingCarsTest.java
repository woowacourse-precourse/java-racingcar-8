package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.RacingCars;
import racingcar.exception.UserInputException;

import java.util.List;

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
    @DisplayName("자동차 경주에 참여하는 자동차들의 주행거리를 비교하여 순위를 매긴다. (내림차순)")
    void rankingRacingCars() {
        // given
        Car car1 = new Car("pobi", 8); // 3등
        Car car2 = new Car("jun", 10); // 2등
        Car car3 = new Car("brown", 17); // 1등
        List<Car> cars = List.of(car1, car2, car3);
        RacingCars racingCars = new RacingCars(cars);

        // when
        List<Car> ranking = racingCars.rank();

        // then
        Assertions.assertThat(ranking).containsExactly(car3, car2, car1);
    }
}
