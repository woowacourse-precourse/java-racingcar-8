package racingcar.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ValidatorTest {

    @DisplayName("시도 횟수가 숫자가 아니면 예외 발생")
    @ParameterizedTest
    @ValueSource(strings = {"a", " ", "1.5", ""})
    void validateTryCount_notANumber(String input) {
        assertThatThrownBy(() -> Validator.validateTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 시도 횟수는 숫자여야 합니다.");
    }

    @DisplayName("시도 횟수가 1 미만이면 예외 발생")
    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-100"})
    void validateTryCount_notPositive(String input) {
        assertThatThrownBy(() -> Validator.validateTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 시도 횟수는 1 이상의 양의 정수여야 합니다.");
    }

    @DisplayName("시도 횟수가 양의 정수면 통과")
    @Test
    void validateTryCount_valid() {
        assertThat(Validator.validateTryCount("5")).isEqualTo(5);
        assertThat(Validator.validateTryCount("1")).isEqualTo(1);
    }

    @DisplayName("자동차 이름이 중복되면 예외 발생")
    @ParameterizedTest
    @ValueSource(strings = {"pobi,pobi", "pobi,woni,pobi", " pobi , pobi"})
    void validateCarNames_duplicated(String input) {
        assertThatThrownBy(() -> Validator.validateCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 자동차 이름은 중복될 수 없습니다.");
    }

    @DisplayName("자동차 이름이 중복되지 않으면 리스트 반환")
    @Test
    void validateCarNames_valid() {
        assertThat(Validator.validateCarNames("pobi,woni,jun")).containsExactly("pobi", "woni", "jun");
    }

    @DisplayName("이름에 공백이 있어도 trim 처리된 리스트 반환")
    @Test
    void validateCarNames_withWhitespace() {
        assertThat(Validator.validateCarNames("  pobi , woni  ,jun")).containsExactly("pobi", "woni", "jun");
    }

    @DisplayName("이름 목록 끝에 쉼표가 있으면 빈 문자열로 처리 (중복 검사 통과)")
    @Test
    void validateCarNames_trailingComma() {
        // "pobi," -> ["pobi", ""]
        // (이후 Car 생성자에서 ""(빈 문자열)을 거부할 것임)
        assertThat(Validator.validateCarNames("pobi,")).containsExactly("pobi", "");
    }
}