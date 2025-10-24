package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


class GameControllerTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 라운드_실행_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    Cars cars = new Cars("pobi,woni");
                    GameController gameController = new GameController(cars, 1);

                    gameController.playRound();

                    List<Car> playedCars = gameController.getCars();
                    assertThat(playedCars.get(0).getPosition()).isEqualTo(1);
                    assertThat(playedCars.get(1).getPosition()).isEqualTo(0);
                },
                MOVING_FORWARD, STOP
        );
    }

    @Test
    void 게임_실행_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    Cars cars = new Cars("pobi,woni");
                    GameController gameController = new GameController(cars, 3);

                    gameController.playGame();

                    List<Car> playedCars = gameController.getCars();
                    assertThat(playedCars.get(0).getPosition()).isEqualTo(3);
                    assertThat(playedCars.get(1).getPosition()).isEqualTo(1);
                },
                MOVING_FORWARD, MOVING_FORWARD,
                MOVING_FORWARD, STOP,
                MOVING_FORWARD, STOP
        );
    }

    @Test
    void 시도_횟수가_0_이하면_예외_발생() {
        Cars cars = new Cars("pobi,woni");

        assertThatThrownBy(() -> new GameController(cars, 0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new GameController(cars, -1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Override
    protected void runMain() {
        Application.main(new String[]{});
    }
}
