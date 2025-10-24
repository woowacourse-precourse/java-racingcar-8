package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import racingcar.domain.Car;
import racingcar.domain.RacingCars;
import racingcar.exception.UserInputException;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RacingCarsTest {

    private static Stream<Arguments> provideRacingCars() {
        Car car1 = new Car("pobi", 8); // 3등
        Car car2 = new Car("jun", 10); // 2등
        Car car3 = new Car("brown", 17); // 1등
        Car car4 = new Car("rumi", 17); // 1등

        List<Car> carsWithOneWinner = List.of(car1, car2, car3); // 단독 우승인 경우
        List<Car> carsWithTwoWinners = List.of(car1, car2, car3, car4); // 공동 우승인 경우

        return Stream.of(
                Arguments.of("단독 우승", carsWithOneWinner, List.of(car3)),
                Arguments.of("공동 우승", carsWithTwoWinners, List.of(car3, car4))
        );
    }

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

    @ParameterizedTest
    @MethodSource("provideRacingCars")
    @DisplayName("주행거리가 가장 긴 우승자를 결정한다. 우승자는 한 명 이상일 수 있다.")
    void determineWinners(String description, List<Car> cars, List<Car> expectedWinners) {
        // given
        RacingCars racingCars = new RacingCars(cars);

        // when
        List<Car> winners = racingCars.determineWinners();

        // then
        assertThat(winners).isEqualTo(expectedWinners);
    }

    @Test
    @DisplayName("경주에 참여하는 자동차가 없는 경우, 예외가 발생한다.")
    void determineWinnersWhenHasNoCars() {
        // given
        RacingCars racingCars = new RacingCars(List.of());

        // when, then
        assertThrows(UserInputException.class, racingCars::determineWinners);
    }
}
