package racingcar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 라운드_테스트() {
        List<Car> cars = List.of(new Car("pobi"), new Car("woni"));
        RacingGame game = new RacingGame();

        assertRandomNumberInRangeTest(
                () -> {
                    game.playRound(cars);
                    assertThat(cars.getFirst().getMoveCount()).isEqualTo(1);
                    assertThat(cars.get(1).getMoveCount()).isEqualTo(0);
                },
                MOVING_FORWARD, STOP
        );
    }
}