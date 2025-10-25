package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import racingcar.controller.RacingGameController;
import racingcar.domain.MoveRule;
import racingcar.domain.WinnerResolver;
import racingcar.domain.generator.NumberGenerator;
import racingcar.io.InputView;
import racingcar.io.OutputView;
import racingcar.io.ResultFormatter;
import racingcar.support.ErrorMessage;
import racingcar.support.ValidationUtils;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RacingGameControllerTest {

    @Nested
    @DisplayName("정상 입력 흐름")
    class ValidFlow {

        @Test
        @DisplayName("컨트롤러는 입력을 받아 검증된 자동차 이름 목록과 시도 횟수를 보관해야 한다")
        void run_setsValidatedInputs() {
            // given
            FakeInputView inputView = new FakeInputView(
                    "pobi,woni,jun", // 자동차 이름 입력
                    "5"              // 시도 횟수 입력
            );
            DummyOutputView outputView = new DummyOutputView();
            DummyResultFormatter resultFormatter = new DummyResultFormatter();
            DummyNumberGenerator numberGenerator = new DummyNumberGenerator();
            MoveRule moveRule = new MoveRule();
            WinnerResolver winnerResolver = new WinnerResolver();

            RacingGameController controller = new RacingGameController(
                    inputView,
                    outputView,
                    resultFormatter,
                    numberGenerator,
                    moveRule,
                    winnerResolver
            );

            // when
            controller.run();

            // then
            assertThat(controller.getValidatedCarNames())
                    .containsExactly("pobi", "woni", "jun");

            assertThat(controller.getValidatedAttemptCount())
                    .isEqualTo(5);
        }
    }

    @Nested
    @DisplayName("잘못된 입력 예외 흐름")
    class InvalidFlow {

        @Test
        @DisplayName("잘못된 자동차 이름 입력일 경우 IllegalArgumentException을 던진다")
        void run_invalidNames_throws() {
            // given
            FakeInputView inputView = new FakeInputView(
                    "pobi", // 하나만 입력 -> 최소 2대 조건 위반
                    "5"
            );
            DummyOutputView outputView = new DummyOutputView();
            DummyResultFormatter resultFormatter = new DummyResultFormatter();
            DummyNumberGenerator numberGenerator = new DummyNumberGenerator();
            MoveRule moveRule = new MoveRule();
            WinnerResolver winnerResolver = new WinnerResolver();

            RacingGameController controller = new RacingGameController(
                    inputView,
                    outputView,
                    resultFormatter,
                    numberGenerator,
                    moveRule,
                    winnerResolver
            );

            // expect
            assertThatThrownBy(controller::run)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.CAR_NAME_MINIMUM_COUNT);
        }

        @Test
        @DisplayName("잘못된 시도 횟수 입력일 경우 IllegalArgumentException을 던진다")
        void run_invalidAttemptCount_throws() {
            // given
            FakeInputView inputView = new FakeInputView(
                    "pobi,woni,jun",
                    "0" // 1 이상이 아님
            );
            DummyOutputView outputView = new DummyOutputView();
            DummyResultFormatter resultFormatter = new DummyResultFormatter();
            DummyNumberGenerator numberGenerator = new DummyNumberGenerator();
            MoveRule moveRule = new MoveRule();
            WinnerResolver winnerResolver = new WinnerResolver();

            RacingGameController controller = new RacingGameController(
                    inputView,
                    outputView,
                    resultFormatter,
                    numberGenerator,
                    moveRule,
                    winnerResolver
            );

            // expect
            assertThatThrownBy(controller::run)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.ATTEMPT_NOT_POSITIVE);
        }
    }

    /*
     * ===== 테스트용 더블들 =====
     * (테스트 안에서만 쓰는 가짜 협력자)
     */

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

    private static class DummyOutputView extends OutputView {
        @Override
        public void printExecutionHeader() {
            // do nothing for test
        }

        @Override
        public void printRoundResult(List<String> lines) {
            // do nothing for test
        }

        @Override
        public void printWinners(String winnersLine) {
            // do nothing for test
        }
    }

    private static class DummyResultFormatter extends ResultFormatter {
        // 기본 동작 그대로 사용해도 무방하지만,
        // 지금 단계에서는 컨트롤러가 아직 호출하지 않으므로 비어 있어도 상관 없음
    }

    private static class DummyNumberGenerator implements NumberGenerator {
        @Override
        public int next() {
            return 4; // 항상 이동 가능한 숫자
        }
    }
}
