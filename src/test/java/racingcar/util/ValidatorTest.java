package racingcar.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ValidatorTest {

    // --- 자동차 이름 유효성 검사 ---
    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외를 던진다.")
    void test_throw_exception_when_name_exceeds_5_chars() {
        assertThatThrownBy(() -> Validator.validateCarNames("pobiii"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("자동차 이름이 중복되면 예외를 던진다.")
    void test_throw_exception_for_duplicate_names() {
        assertThatThrownBy(() -> Validator.validateCarNames("pobi, pobi"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("자동차 이름이 공백이면 예외를 던진다.")
    void test_throw_exception_for_blank_name() {
        assertThatThrownBy(() -> Validator.validateCarNames("pobi,,woni"))
                .isInstanceOf(IllegalArgumentException.class);
    }


    // --- 시도 횟수 유효성 검사 ---
    @Test
    @DisplayName("시도 횟수가 숫자가 아니면 예외를 던진다.")
    void test_throw_exception_for_non_numeric_try_count() {
        assertThatThrownBy(() -> Validator.validateTryCount("a")) // 문자열일 때
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> Validator.validateTryCount("")) // 빈 값일 때
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("시도 횟수가 숫자가 1 미만이면 예외를 던진다.")
    void test_throw_exception_for_try_count_less_than_1() {
        assertThatThrownBy(() -> Validator.validateTryCount("0")) // 0일 때
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> Validator.validateTryCount("-1")) // 음수일 때
                .isInstanceOf(IllegalArgumentException.class);

    }
}