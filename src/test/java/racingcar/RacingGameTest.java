package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import racingcar.domain.Car;
import racingcar.domain.RacingCars;
import racingcar.domain.RacingGame;
import racingcar.exception.UserInputException;

import java.util.List;
import java.util.stream.Stream;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RacingGameTest {

    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;
    private static final int INVALID_RANDOM_VALUE = -1;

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
    @DisplayName("각 회차마다 자동차들의 전진 여부를 결정한다. 무작위 값이 4 이상일 때 자동차를 전진시킨다.")
    void decideToMoveForward() {
        assertRandomNumberInRangeTest(
                () -> {
                    // given
                    Car car1 = new Car("pobi", 0); // 무작위값 4가 나온다고 가정
                    Car car2 = new Car("jun", 0); // 무작위값 3이 나온다고 가정
                    RacingCars racingCars = new RacingCars(List.of(car1, car2));
                    RacingGame racingGame = new RacingGame(racingCars);

                    // when
                    racingGame.decideRacingCarsMoveOrNot();

                    // then
                    assertThat(car1.getMileage()).isEqualTo(1); // 전진
                    assertThat(car2.getMileage()).isEqualTo(0); // 정지
                },
                MOVING_FORWARD, STOP
        );
    }

    @Test
    @DisplayName("자동차들의 전진 여부 결정 시, 무작위 값이 유효한 범위를 벗어나면 예외가 발생한다.")
    void decideToMoveForward_invalid_range() {
        assertRandomNumberInRangeTest(
                () -> {
                    // given
                    Car car1 = new Car("pobi", 0);
                    RacingCars racingCars = new RacingCars(List.of(car1));
                    RacingGame racingGame = new RacingGame(racingCars);

                    // when, then
                    assertThrows(IllegalArgumentException.class, racingGame::decideRacingCarsMoveOrNot);
                },
                INVALID_RANDOM_VALUE
        );
    }

    @ParameterizedTest
    @MethodSource("provideRacingCars")
    @DisplayName("자동차들 중에서 주행거리가 가장 긴 우승자를 결정한다.")
    void determineWinners(String description, List<Car> cars, List<Car> expectedWinners) {
        // given
        RacingCars racingCars = new RacingCars(cars);
        RacingGame racingGame = new RacingGame(racingCars);

        // when
        List<Car> winners = racingGame.determineWinners();

        // then
        assertThat(winners).isEqualTo(expectedWinners);
    }

    @Test
    @DisplayName("경주에 참여하는 자동차가 없는 경우, 예외가 발생한다.")
    void determineWinnersWhenHasNoCars() {
        // given
        RacingCars racingCars = new RacingCars(List.of());
        RacingGame racingGame = new RacingGame(racingCars);

        // when, then
        assertThrows(UserInputException.class, racingGame::determineWinners);
    }
}
