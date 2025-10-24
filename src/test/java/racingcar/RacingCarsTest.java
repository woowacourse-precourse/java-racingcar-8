package racingcar;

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

}
