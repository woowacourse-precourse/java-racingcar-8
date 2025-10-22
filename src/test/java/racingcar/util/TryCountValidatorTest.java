package racingcar.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TryCountValidatorTest {

    @Test
    @DisplayName("유효한 숫자(1 이상)를 입력하면 예외가 발생하지 않는다.")
    void validateTryCount_success() {
        // when & then
        assertThatCode(() -> TryCountValidator.validateTryCount("5"))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("유효한 숫자(1 이상)를 입력하면 해당 숫자를 반환한다.")
    void validateTryCount_return_value() {
        // when
        int count = TryCountValidator.validateTryCount("3");

        // then
        assertThat(count).isEqualTo(3);
    }

    @ParameterizedTest
    @DisplayName("숫자 외의 문자를 입력하면 IllegalArgumentException을 던진다.")
    @ValueSource(strings = {"a", " ", "1a", ""})
    void validateTryCount_not_a_number(String input) {
        // when & then
        assertThatThrownBy(() -> TryCountValidator.validateTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자로만 입력해야 합니다.");
    }

    @ParameterizedTest
    @DisplayName("0 이하의 숫자를 입력하면 IllegalArgumentException을 던진다.")
    @ValueSource(strings = {"0", "-1", "-100"})
    void validateTryCount_zero_or_negative(String input) {
        // when & then
        assertThatThrownBy(() -> TryCountValidator.validateTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0보다 커야 합니다.");
    }

    @Test
    @DisplayName("입력이 null이면 IllegalArgumentException을 던진다.")
    void validateTryCount_null_input() {
        // when & then
        assertThatThrownBy(() -> TryCountValidator.validateTryCount(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자로만 입력해야 합니다.");
    }

    @ParameterizedTest
    @DisplayName("숫자 앞뒤에 공백이 포함되면 IllegalArgumentException을 던진다.")
    @ValueSource(strings = {" 5", "5 ", " 5 "})
    void validateTryCount_with_spaces(String input) {
        // when & then
        assertThatThrownBy(() -> TryCountValidator.validateTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자로만 입력해야 합니다.");
    }

    @Test
    @DisplayName("Integer 범위를 벗어난 숫자는 IllegalArgumentException을 던진다.")
    void validateTryCount_out_of_integer_range() {
        // given
        String largerThanMaxInt = "2147483648"; // Integer.MAX_VALUE + 1

        // when & then
        assertThatThrownBy(() -> TryCountValidator.validateTryCount(largerThanMaxInt))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자로만 입력해야 합니다.");
    }

    @Test
    @DisplayName("유효한 경계값인 1을 입력하면 성공한다.")
    void validateTryCount_boundary_one_success() {
        // when & then
        assertThatCode(() -> TryCountValidator.validateTryCount("1"))
                .doesNotThrowAnyException();

        assertThat(TryCountValidator.validateTryCount("1")).isEqualTo(1);
    }
}