package racingcar.controller;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.service.RacingGameService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameControllerTest {
    static class FakeInputView extends InputView {
        @Override
        public String getNames() {
            return "pobi,woni";
        }

        @Override
        public String getCount() {
            return "2";
        }
    }

    static class FakeOutputView extends OutputView {
        private List<String> winners;
        private int roundCount = 0;

        @Override
        public void printMessage() {
            // do nothing
        }

        @Override
        public void printRoundResult(List<Car> cars) {
            roundCount++;
        }

        @Override
        public void printWinners(List<String> winners) {
            this.winners = winners;
        }

        public List<String> getWinners() {
            return winners;
        }

        public int getRoundCount() {
            return roundCount;
        }
    }
    @Test
    void 컨트롤러가_입력값을_받아_게임을_실행하고_우승자를_반환한다() {
        InputView inputView = new FakeInputView();
        FakeOutputView outputView = new FakeOutputView();
        RacingGameService service = new RacingGameService();
        RacingGameController controller = new RacingGameController(inputView, outputView, service);

        controller.run();

        assertThat(outputView.getRoundCount()).isGreaterThan(0);

        assertThat(outputView.getWinners()).isNotNull();
        assertThat(outputView.getWinners()).isNotEmpty();

    }
}
