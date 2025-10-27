package racingcar.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThatList;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    @DisplayName("자동차 이름들로 Car 인스턴스를 만든다")
    void 자동차_이름_Car_인스턴스() {
        //given
        List<String> carNames = List.of("wow", "omg", "dding");

        //when
        Cars cars = Cars.createByNames(carNames);

        //then
        assertThatList(cars.getCarList())
                .map(Car::getName)
                .containsExactlyInAnyOrderElementsOf(carNames);
    }

    @Test
    @DisplayName("자동차들을 전진시킬 수 있다")
    void 자동차들_전진() {
        //given
        List<String> carNames = List.of("wow", "omg", "dding");
        Cars cars = Cars.createByNames(carNames);

        //when
        assertRandomNumberInRangeTest(
                cars::driveAll,
                MOVING_FORWARD, MOVING_FORWARD, STOP
        );

        //then
        assertThatList(cars.getCarList())
                .map(Car::getPosition)
                .containsExactly(1, 1, 0);
    }

    @Test
    @DisplayName("승자를 판단할 수 있다")
    void 승자_판정() {
        //given
        List<String> carNames = List.of("wow", "omg", "dding");
        Cars cars = Cars.createByNames(carNames);
        assertRandomNumberInRangeTest(
                cars::driveAll,
                MOVING_FORWARD, STOP, MOVING_FORWARD
        );

        //when
        Cars winners = cars.determineWinners();

        //then
        assertThatList(winners.getCarList())
                .map(Car::getName)
                .containsExactlyInAnyOrder("wow", "dding");
    }
}
