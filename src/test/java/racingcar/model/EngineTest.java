package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class EngineTest {

    @ParameterizedTest(name = "입력: \"{0}\" -> 기대값: {1}")
    @DisplayName("랜덤 숫자에 따른 전진 테스트")
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    void moveWhenNumberIsBiggerThanThreeTest(int providedFixedNumber) {
        Engine engine = new TestEngine(providedFixedNumber);
        assertThat(engine.checkIgnitionConditionIsMeet()).isTrue();
    }

    @ParameterizedTest(name = "입력: \"{0}\" -> 기대값: {1}")

    @DisplayName("랜덤 숫자에 따른 정지 테스트")
    @ValueSource(ints = {0, 1, 2, 3})
    void stopWhenNumberIsSmallerThanFourTest(int providedFixedNumber) {
        TestEngine testEngine = new TestEngine(providedFixedNumber);
        assertThat(testEngine.checkIgnitionConditionIsMeet()).isFalse();
    }

    static class TestEngine extends Engine {

        private final int fixedNumber;

        TestEngine(int fixedNumber) {
            this.fixedNumber = fixedNumber;
        }

        @Override
        protected int generateRandomNumber() {
            return fixedNumber;
        }
    }
}