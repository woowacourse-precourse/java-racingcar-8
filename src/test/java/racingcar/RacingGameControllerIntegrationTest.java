package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.controller.RacingGameController;
import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.MoveRule;
import racingcar.domain.Race;
import racingcar.domain.RoundSnapshot;
import racingcar.domain.WinnerResolver;
import racingcar.domain.generator.NumberGenerator;
import racingcar.io.InputView;
import racingcar.io.OutputView;
import racingcar.io.ResultFormatter;
import racingcar.support.ErrorMessage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RacingGameControllerIntegrationTest {

    @Test
    @DisplayName("컨트롤러는 전체 게임을 실행하고 라운드별 결과와 최종 우승자를 순서대로 출력한다")
    void controller_runs_full_game_and_prints_results() {

        FakeInputView inputView = new FakeInputView(
                "pobi,woni,jun",
                "2"
        );
        SpyOutputView outputView = new SpyOutputView();
        NumberGenerator fakeNumberGenerator = new FakeNumberGenerator(
                4,3,4,  // round1 pobi,woni,jun
                3,3,9   // round2 pobi,woni,jun
        );
        MoveRule moveRule = new MoveRule();
        WinnerResolver winnerResolver = new WinnerResolver();

        RacingGameController controller = new RacingGameController(
                inputView,
                outputView,
                fakeNumberGenerator,
                moveRule,
                winnerResolver
        );

        controller.run();

        List<String> printed = outputView.getPrintedLines();
        assertThat(printed).containsExactly(
                "실행 결과",
                "pobi : -",
                "woni : ",
                "jun : -",
                "",
                "pobi : -",
                "woni : ",
                "jun : --",
                "",
                "최종 우승자 : jun"
        );
    }

    @Test
    @DisplayName("비정상 시나리오(입력 차량 수: 한 대 이하)에서 컨트롤러는 IllegalArgumentException을 던지고 출력은 없다")
    void controller_throws_on_abnormal_scenario() {
        FakeInputView inputView = new FakeInputView(
                "pobi", // 한 대만
                "2"
        );
        SpyOutputView outputView = new SpyOutputView();
        NumberGenerator fakeNumberGenerator = new FakeNumberGenerator(4,4,4);
        MoveRule moveRule = new MoveRule();
        WinnerResolver winnerResolver = new WinnerResolver();

        RacingGameController controller = new RacingGameController(
                inputView,
                outputView,
                fakeNumberGenerator,
                moveRule,
                winnerResolver
        );

        assertThatThrownBy(controller::run)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.CAR_NAME_MINIMUM_COUNT);

        assertThat(outputView.getPrintedLines()).isEmpty();
    }

    @Test
    @DisplayName("잘못된 자동차 이름 입력(빈 이름 포함)일 경우 컨트롤러는 IllegalArgumentException을 던지고 출력은 없다")
    void controller_throws_on_empty_car_name() {
        FakeInputView inputView = new FakeInputView(
                "pobi,,jun", // 쉼표 두 개 → 빈 이름 포함
                "2"
        );
        SpyOutputView outputView = new SpyOutputView();
        NumberGenerator fakeNumberGenerator = new FakeNumberGenerator(4,4,4);
        MoveRule moveRule = new MoveRule();
        WinnerResolver winnerResolver = new WinnerResolver();

        RacingGameController controller = new RacingGameController(
                inputView,
                outputView,
                fakeNumberGenerator,
                moveRule,
                winnerResolver
        );

        assertThatThrownBy(controller::run)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.CAR_NAME_EMPTY);

        // 출력은 없어야 함
        assertThat(outputView.getPrintedLines()).isEmpty();
    }


    // -------- test fakes / spies --------

    private static class FakeInputView extends InputView {

        private final String carNamesInput;
        private final String attemptCountInput;

        private FakeInputView(String carNamesInput, String attemptCountInput) {
            this.carNamesInput = carNamesInput;
            this.attemptCountInput = attemptCountInput;
        }

        @Override
        public String readCarNames() {
            return carNamesInput;
        }

        @Override
        public String readAttemptCount() {
            return attemptCountInput;
        }
    }

    private static class SpyOutputView extends OutputView {

        private final List<String> printedLines = new ArrayList<>();

        @Override
        public void printExecutionHeader() {
            printedLines.add("실행 결과");
        }

        @Override
        public void printRoundResult(List<String> roundLines) {
            printedLines.addAll(roundLines);
            printedLines.add(""); // 라운드 사이 빈 줄
        }

        @Override
        public void printWinners(String winnersLine) {
            printedLines.add(winnersLine);
        }

        public List<String> getPrintedLines() {
            return printedLines;
        }
    }

    private static class FakeNumberGenerator implements NumberGenerator {
        private final List<Integer> sequence;
        private int index = 0;

        private FakeNumberGenerator(Integer... numbers) {
            this.sequence = Arrays.asList(numbers);
        }

        @Override
        public int next() {
            int value = sequence.get(index);
            index++;
            return value;
        }
    }
}
