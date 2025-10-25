package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.RacingCars;
import racingcar.domain.RacingGame;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

public class RacingGameTest {

    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    @DisplayName("0에서 9 사이의 무작위 값이 4 이상이면, 자동차를 전진시킨다.")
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
}
