package racingcar.io;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * InputHandler 클래스의 테스트 클래스
 * 사용자 입력 처리 기능을 테스트한다.
 */
class InputHandlerTest {

    @Test
    @DisplayName("자동차 이름이 정상적으로 검증되어야 한다")
    void validateCarNamesInput_정상_케이스() {
        // given
        String carNames = "pobi,woni,jun";

        // when
        List<String> result = InputHandler.inputCarNames(carNames);

        // then
        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외가 발생해야 한다")
    void validateCarNamesInput_이름_길이_초과() {
        // given
        String carNames = "pobi,javaji,jun";

        // when & then
        assertThatThrownBy(() -> InputHandler.inputCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하여야 합니다.");
    }

    @Test
    @DisplayName("자동차 이름이 비어있으면 필터링되어 정상 처리되어야 한다")
    void validateCarNamesInput_빈_이름() {
        // given
        String carNames = "pobi,,jun";

        // when
        List<String> result = InputHandler.inputCarNames(carNames);

        // then
        assertThat(result).containsExactly("pobi", "jun");
    }

    @Test
    @DisplayName("자동차 이름 입력이 null이면 예외가 발생해야 한다")
    void validateCarNamesInput_null_입력() {
        // when & then
        assertThatThrownBy(() -> InputHandler.inputCarNames(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름을 입력해주세요.");
    }

    @Test
    @DisplayName("자동차 이름 입력이 빈 문자열이면 예외가 발생해야 한다")
    void validateCarNamesInput_빈_문자열() {
        // when & then
        assertThatThrownBy(() -> InputHandler.inputCarNames(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름을 입력해주세요.");
    }

    @Test
    @DisplayName("자동차 이름 입력이 공백만 있으면 예외가 발생해야 한다")
    void validateCarNamesInput_공백만_있는_입력() {
        // when & then
        assertThatThrownBy(() -> InputHandler.inputCarNames("   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름을 입력해주세요.");
    }

    @Test
    @DisplayName("자동차 이름에 공백이 포함되어도 정상 처리되어야 한다")
    void validateCarNamesInput_공백_포함_이름() {
        // given
        String carNames = " pobi , woni , jun ";

        // when
        List<String> result = InputHandler.inputCarNames(carNames);

        // then
        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("시도 횟수가 정상적으로 검증되어야 한다")
    void validateAttemptCountInput_정상_케이스() {
        // given
        String attemptCount = "5";

        // when
        int result = InputHandler.inputAttemptCount(attemptCount);

        // then
        assertThat(result).isEqualTo(5);
    }

    @Test
    @DisplayName("시도 횟수가 0이면 예외가 발생해야 한다")
    void validateAttemptCountInput_0_입력() {
        // given
        String attemptCount = "0";

        // when & then
        assertThatThrownBy(() -> InputHandler.inputAttemptCount(attemptCount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 1 이상이어야 합니다.");
    }

    @Test
    @DisplayName("시도 횟수가 음수이면 예외가 발생해야 한다")
    void validateAttemptCountInput_음수_입력() {
        // given
        String attemptCount = "-1";

        // when & then
        assertThatThrownBy(() -> InputHandler.inputAttemptCount(attemptCount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 1 이상이어야 합니다.");
    }

    @Test
    @DisplayName("시도 횟수가 숫자가 아니면 예외가 발생해야 한다")
    void validateAttemptCountInput_숫자_아님() {
        // given
        String attemptCount = "abc";

        // when & then
        assertThatThrownBy(() -> InputHandler.inputAttemptCount(attemptCount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 숫자여야 합니다.");
    }

    @Test
    @DisplayName("시도 횟수 입력이 null이면 예외가 발생해야 한다")
    void validateAttemptCountInput_null_입력() {
        // when & then
        assertThatThrownBy(() -> InputHandler.inputAttemptCount(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수를 입력해주세요.");
    }

    @Test
    @DisplayName("시도 횟수 입력이 빈 문자열이면 예외가 발생해야 한다")
    void validateAttemptCountInput_빈_문자열() {
        // when & then
        assertThatThrownBy(() -> InputHandler.inputAttemptCount(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수를 입력해주세요.");
    }

    @Test
    @DisplayName("시도 횟수 입력이 공백만 있으면 예외가 발생해야 한다")
    void validateAttemptCountInput_공백만_있는_입력() {
        // when & then
        assertThatThrownBy(() -> InputHandler.inputAttemptCount("   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수를 입력해주세요.");
    }

    @Test
    @DisplayName("시도 횟수에 공백이 포함되어도 정상 처리되어야 한다")
    void validateAttemptCountInput_공백_포함_입력() {
        // given
        String attemptCount = " 5 ";

        // when
        int result = InputHandler.inputAttemptCount(attemptCount);

        // then
        assertThat(result).isEqualTo(5);
    }

    @ParameterizedTest
    @ValueSource(strings = {"pobi", "woni", "jun", "car1", "test"})
    @DisplayName("5자 이하의 자동차 이름은 정상적으로 검증되어야 한다")
    void validateCarNamesInput_5자_이하_이름들(String carName) {
        // when
        List<String> result = InputHandler.inputCarNames(carName);

        // then
        assertThat(result).containsExactly(carName);
    }

    @ParameterizedTest
    @ValueSource(strings = {"javaji", "racing", "winner", "abcdef"})
    @DisplayName("6자 이상의 자동차 이름은 예외가 발생해야 한다")
    void validateCarNamesInput_6자_이상_이름들(String carName) {
        // when & then
        assertThatThrownBy(() -> InputHandler.inputCarNames(carName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하여야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"1", "5", "10", "100"})
    @DisplayName("1 이상의 시도 횟수는 정상적으로 검증되어야 한다")
    void validateAttemptCountInput_1이상_값들(String attemptCount) {
        // when
        int result = InputHandler.inputAttemptCount(attemptCount);

        // then
        assertThat(result).isEqualTo(Integer.parseInt(attemptCount));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-10"})
    @DisplayName("1 미만의 시도 횟수는 예외가 발생해야 한다")
    void validateAttemptCountInput_1미만_값들(String attemptCount) {
        // when & then
        assertThatThrownBy(() -> InputHandler.inputAttemptCount(attemptCount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 1 이상이어야 합니다.");
    }
}
