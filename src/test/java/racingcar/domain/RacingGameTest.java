package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.view.OutputView;

import java.util.Arrays;
import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {

    @DisplayName("게임 라운드 진행 시 랜덤 값에 따라 자동차들이 이동한다")
    @Test
    void playRound() {
        assertRandomNumberInRangeTest(
            () -> {
                List<String> carNames = Arrays.asList("pobi", "woni");
                Cars cars = new Cars(carNames);
                OutputView outputView = new OutputView();
                RacingGame game = new RacingGame(cars, outputView);

                game.playRound();

                List<Car> carList = game.getCars().getCars();
                assertThat(carList.get(0).getPosition()).isEqualTo(1);
                assertThat(carList.get(1).getPosition()).isEqualTo(0);
            },
            4, 3
        );
    }

    @DisplayName("여러 라운드 진행 시 자동차 위치가 누적된다")
    @Test
    void playMultipleRounds() {
        assertRandomNumberInRangeTest(
            () -> {
                List<String> carNames = Arrays.asList("pobi", "woni");
                Cars cars = new Cars(carNames);
                OutputView outputView = new OutputView();
                RacingGame game = new RacingGame(cars, outputView);

                game.playRound();
                game.playRound();

                List<Car> carList = game.getCars().getCars();
                assertThat(carList.get(0).getPosition()).isEqualTo(2);
                assertThat(carList.get(1).getPosition()).isEqualTo(1);
            },
            4, 5, 4, 3
        );
    }

    @DisplayName("입력받은 횟수만큼 게임을 반복 실행한다")
    @Test
    void playWithAttemptCount() {
        assertRandomNumberInRangeTest(
            () -> {
                List<String> carNames = Arrays.asList("pobi", "woni");
                Cars cars = new Cars(carNames);
                OutputView outputView = new OutputView();
                RacingGame game = new RacingGame(cars, outputView);

                game.play(3);

                List<Car> carList = game.getCars().getCars();
                assertThat(carList.get(0).getPosition()).isEqualTo(2);
                assertThat(carList.get(1).getPosition()).isEqualTo(3);
            },
            4, 5, 3, 4, 4, 4
        );
    }
}


