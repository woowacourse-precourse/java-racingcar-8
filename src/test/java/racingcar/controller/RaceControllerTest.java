package racingcar.controller;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.NumberSource;
import racingcar.io.Input;
import racingcar.io.Output;

class RaceControllerTest {

    @Test
    @DisplayName("정상적인 레이스를 실행한다")
    void run() {
        // given
        TestInput input = new TestInput(new String[]{"pobi", "woni"}, 3);
        TestOutput output = new TestOutput();
        NumberSource numberSource = () -> 4; // 항상 전진

        RaceController controller = new RaceController(input, output, numberSource);

        // when
        controller.run();

        // then
        // 출력 검증
        output.assertStartCalled();
        output.assertRoundCalledTimes(3);
        output.assertWinnersCalled();
    }

    @Test
    @DisplayName("자동차 이름이 null인 경우 예외가 발생한다")
    void runWithNullCarName() {
        // given
        TestInput input = new TestInput(new String[]{null, "woni"}, 3);
        TestOutput output = new TestOutput();
        NumberSource numberSource = () -> 4;

        RaceController controller = new RaceController(input, output, numberSource);

        // when & then
        assertThatThrownBy(controller::run)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 null일 수 없습니다.");
    }

    @Test
    @DisplayName("자동차 이름이 빈 문자열인 경우 예외가 발생한다")
    void runWithBlankCarName() {
        // given
        TestInput input = new TestInput(new String[]{"", "woni"}, 3);
        TestOutput output = new TestOutput();
        NumberSource numberSource = () -> 4;

        RaceController controller = new RaceController(input, output, numberSource);

        // when & then
        assertThatThrownBy(controller::run)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 비어 있을 수 없습니다.");
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과하는 경우 예외가 발생한다")
    void runWithLongCarName() {
        // given
        TestInput input = new TestInput(new String[]{"pobi123", "woni"}, 3);
        TestOutput output = new TestOutput();
        NumberSource numberSource = () -> 4;

        RaceController controller = new RaceController(input, output, numberSource);

        // when & then
        assertThatThrownBy(controller::run)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자를 초과할 수 없습니다.");
    }

    @Test
    @DisplayName("자동차 이름이 중복인 경우 예외가 발생한다")
    void runWithDuplicateCarName() {
        // given
        TestInput input = new TestInput(new String[]{"pobi", "pobi"}, 3);
        TestOutput output = new TestOutput();
        NumberSource numberSource = () -> 4;

        RaceController controller = new RaceController(input, output, numberSource);

        // when & then
        assertThatThrownBy(controller::run)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 중복될 수 없습니다.");
    }

    @Test
    @DisplayName("자동차가 0대인 경우 예외가 발생한다")
    void runWithZeroCars() {
        // given
        TestInput input = new TestInput(new String[]{}, 3);
        TestOutput output = new TestOutput();
        NumberSource numberSource = () -> 4;

        RaceController controller = new RaceController(input, output, numberSource);

        // when & then
        assertThatThrownBy(controller::run)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차는 한 대 이상이어야 합니다.");
    }

    @Test
    @DisplayName("시도 횟수가 0인 경우 예외가 발생한다")
    void runWithZeroRounds() {
        // given
        TestInput input = new TestInput(new String[]{"pobi", "woni"}, 0);
        TestOutput output = new TestOutput();
        NumberSource numberSource = () -> 4;

        RaceController controller = new RaceController(input, output, numberSource);

        // when & then
        assertThatThrownBy(controller::run)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도할 회수는 1 이상이어야 합니다.");
    }

    @Test
    @DisplayName("시도 횟수가 음수인 경우 예외가 발생한다")
    void runWithNegativeRounds() {
        // given
        TestInput input = new TestInput(new String[]{"pobi", "woni"}, -1);
        TestOutput output = new TestOutput();
        NumberSource numberSource = () -> 4;

        RaceController controller = new RaceController(input, output, numberSource);

        // when & then
        assertThatThrownBy(controller::run)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도할 회수는 1 이상이어야 합니다.");
    }

    @Test
    @DisplayName("1회만 시도하는 경우")
    void runWithOneRound() {
        // given
        TestInput input = new TestInput(new String[]{"pobi", "woni"}, 1);
        TestOutput output = new TestOutput();
        NumberSource numberSource = () -> 4;

        RaceController controller = new RaceController(input, output, numberSource);

        // when
        controller.run();

        // then
        output.assertStartCalled();
        output.assertRoundCalledTimes(1);
        output.assertWinnersCalled();
    }

    // 테스트용 Input 구현체
    private static class TestInput implements Input {
        private final String[] carNames;
        private final int rounds;

        public TestInput(String[] carNames, int rounds) {
            this.carNames = carNames;
            this.rounds = rounds;
        }

        @Override
        public String[] readCarNames() {
            return carNames;
        }

        @Override
        public int readRoundsNumber() {
            return rounds;
        }
    }

    // 테스트용 Output 구현체
    private static class TestOutput implements Output {
        private boolean startCalled = false;
        private int roundCalledCount = 0;
        private boolean winnersCalled = false;

        @Override
        public void showStart() {
            startCalled = true;
        }

        @Override
        public void showRound(List<Car> entries) {
            roundCalledCount++;
        }

        @Override
        public void showWinners(List<Car> winners) {
            winnersCalled = true;
        }

        public void assertStartCalled() {
            if (!startCalled) {
                throw new AssertionError("showStart was not called");
            }
        }

        public void assertRoundCalledTimes(int expected) {
            if (roundCalledCount != expected) {
                throw new AssertionError(
                        "Expected showRound to be called " + expected + " times, but was called " + roundCalledCount
                                + " times");
            }
        }

        public void assertWinnersCalled() {
            if (!winnersCalled) {
                throw new AssertionError("showWinners was not called");
            }
        }
    }
}
