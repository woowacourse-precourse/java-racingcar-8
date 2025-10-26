package racingcar.validation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AttemptCountValidatorTest {

    @DisplayName("양수 입력 시 검증을 통과한다")
    void validateAttemptCount_PositiveNumber() {
        // given
        int attemptCount = 5;
        // when & then
        AttemptCountValidator.validateAttemptCount(attemptCount);
    }

    @Test
    @DisplayName("0 입력 시 IllegalArgumentException이 발생한다")
    void validateAttemptCount_Zero() {
        // given
        int attemptCount = 0;

        // when & then
        assertThatThrownBy(() -> AttemptCountValidator.validateAttemptCount(attemptCount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 1 이상이어야 합니다.");
    }

    @Test
    @DisplayName("음수 입력 시 IllegalArgumentException이 발생한다")
    void validateAttemptCount_NegativeNumber() {
        // given
        int attemptCount = -1;

        // when & then
        assertThatThrownBy(() -> AttemptCountValidator.validateAttemptCount(attemptCount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 1 이상이어야 합니다.");
    }

    @Test
    @DisplayName("문자열이 숫자가 아닐 때 IllegalArgumentException이 발생한다")
    void validateAttemptCountString_NonNumeric() {
        // given
        String input = "abc";

        // when & then
        assertThatThrownBy(() -> AttemptCountValidator.validateAttemptCountString(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 숫자여야 합니다.");
    }

    @Test
    @DisplayName("숫자와 문자가 섞인 입력 시 IllegalArgumentException이 발생한다")
    void validateAttemptCountString_MixedInput() {
        // given
        String input = "5abc";

        // when & then
        assertThatThrownBy(() -> AttemptCountValidator.validateAttemptCountString(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 숫자여야 합니다.");
    }

    @Test
    @DisplayName("빈 문자열 입력 시 IllegalArgumentException이 발생한다")
    void validateAttemptCountString_EmptyString() {
        // given
        String input = "";

        // when & then
        assertThatThrownBy(() -> AttemptCountValidator.validateAttemptCountString(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 숫자여야 합니다.");
    }

    @Test
    @DisplayName("공백만 입력 시 IllegalArgumentException이 발생한다")
    void validateAttemptCountString_BlankString() {
        // given
        String input = "   ";

        // when & then
        assertThatThrownBy(() -> AttemptCountValidator.validateAttemptCountString(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 숫자여야 합니다.");
    }

    @Test
    @DisplayName("null 입력 시 IllegalArgumentException이 발생한다")
    void validateAttemptCountString_Null() {
        // given
        String input = null;

        // when & then
        assertThatThrownBy(() -> AttemptCountValidator.validateAttemptCountString(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 null일 수 없습니다.");
    }

}
