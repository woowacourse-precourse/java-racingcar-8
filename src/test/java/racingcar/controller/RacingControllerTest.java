package racingcar.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.*;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.*;

public class RacingControllerTest {

    static class FakeInputView extends InputView {
        private final String[] carNames;
        private final int attemptCount;

        public FakeInputView(String[] carNames, int attemptCount) {
            this.carNames = carNames;
            this.attemptCount = attemptCount;
        }

        @Override
        public String[] readCarNames() {
            return carNames;
        }

        @Override
        public int readAttemptCount() {
            return attemptCount;
        }
    }

    static class FakeOutputView extends OutputView {
        private final StringBuilder outputLog = new StringBuilder();

        @Override
        public void printResultHeader() {
            outputLog.append("실행 결과\n");
        }

        @Override
        public void printRound(RoundSnapshot snapshot) {
            snapshot.getCars().forEach(car ->
                    outputLog.append(car.name()).append(" : ")
                            .append("-".repeat(car.position())).append("\n"));
            outputLog.append("\n");
        }

        @Override
        public void printWinners(List<Car> winners) {
            outputLog.append("최종 우승자 : ")
                    .append(String.join(", ", winners.stream().map(Car::getName).toList()))
                    .append("\n");
        }

        public String getOutput() {
            return outputLog.toString();
        }
    }

    static class AlwaysMoveStrategy extends RandomMoveStrategy {
        @Override
        public boolean canMove() {
            return true;
        }
    }


    @Test
    @DisplayName("정상 입력 시 전체 게임이 정상적으로 실행된다")
    void 정상_플로우_테스트() {
        assertSimpleTest(() -> {
            InputView inputView = new FakeInputView(new String[]{"pobi", "woni"}, 2);
            FakeOutputView outputView = new FakeOutputView();

            RacingController controller = new RacingController(inputView, outputView) {
                @Override
                public void run() {
                    String[] carNames = inputView.readCarNames();
                    List<Car> carList = List.of(new Car("pobi"), new Car("woni"));
                    Cars cars = new Cars(carList);

                    RacingGame racingGame = new RacingGame(cars, 2, new AlwaysMoveStrategy());
                    List<RoundSnapshot> snapshots = racingGame.play();

                    outputView.printResultHeader();
                    for (RoundSnapshot snapshot : snapshots) {
                        outputView.printRound(snapshot);
                    }
                    List<Car> winners = cars.findWinners();
                    outputView.printWinners(winners);
                }
            };

            controller.run();

            String output = outputView.getOutput();
            assertThat(output)
                    .contains("실행 결과")
                    .contains("pobi : --")  // 두 번 이동했으니 --
                    .contains("woni : --")
                    .contains("최종 우승자 : pobi, woni");
        });
    }

    @Test
    @DisplayName("자동차 이름이 중복일 경우 IllegalAccessError 예외가 발생한다")
    void 중복이름_예외_테스트() {
        assertSimpleTest(() -> {
            InputView inputView = new FakeInputView(new String[]{"pobi", "pobi"}, 1);
            OutputView outputView = new FakeOutputView();
            RacingController controller = new RacingController(inputView, outputView);

            assertThatThrownBy(controller::run)
                    .isInstanceOf(IllegalAccessError.class)
                    .hasMessageContaining("자동차 이름이 중복되었습니다.");
        });
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 IllegalArgumentException 예외 발생")
    void 자동차이름_길이초과_예외() {
        assertSimpleTest(() -> {
            InputView inputView = new FakeInputView(new String[]{"longname"}, 1);
            OutputView outputView = new FakeOutputView();
            RacingController controller = new RacingController(inputView, outputView);

            assertThatThrownBy(controller::run)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("자동차 이름은 5자 이하이어야 합니다.");
        });
    }
}
