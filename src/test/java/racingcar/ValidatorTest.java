package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ValidatorTest {

    @Test
    void 이름_파싱_및_유효성검사_테스트() {
        assertThat(Validator.validateAndParseNames("a,b")).containsExactly("a", "b");
    }

    @Test
    @DisplayName(",가 연속으로 2개 주어진 경우")
    void 잘못된_이름_예외_테스트1() {
        assertThatThrownBy(() -> Validator.validateAndParseNames("a,,b")).hasMessage("각 이름은 1글자 이상, 5글자 이하여야 합니다.");
    }

    @Test
    @DisplayName("이름이 6글자 이상인 경우")
    void 잘못된_이름_예외_테스트2() {
        assertThatThrownBy(() -> Validator.validateAndParseNames("abcdef,abc")).hasMessage("각 이름은 1글자 이상, 5글자 이하여야 합니다.");
    }

    @Test
    @DisplayName("문자열이 주어지지 않은 경우")
    void 잘못된_이름_예외_테스트3() {
        assertThatThrownBy(() -> Validator.validateAndParseNames("")).hasMessage("이름을 입력해주세요.");
    }

    @Test
    void 시도_횟수_테스트() {
        assertThat(Validator.validateAttempts("10")).isEqualTo(10);
    }

    @Test
    @DisplayName("시도횟수를 입력하지 않은 경우")
    void 잘못된_시도횟수_예외_테스트1() {
        assertThatThrownBy(() -> Validator.validateAttempts("")).hasMessage("시도 횟수를 입력해주세요.");
    }

    @Test
    @DisplayName("숫자 이외의 문자를 입력한 경우")
    void 잘못된_시도횟수_예외_테스트2() {
        assertThatThrownBy(() -> Validator.validateAttempts("hello")).hasMessage("시도 횟수는 1 이상의 정수여야 합니다.");
    }

    @Test
    @DisplayName("1 이상의 정수를 입력하지 않은 경우")
    void 잘못된_시도횟수_예외_테스트3() {
        assertThatThrownBy(() -> Validator.validateAttempts("1.2")).hasMessage("시도 횟수는 1 이상의 정수여야 합니다.");
        assertThatThrownBy(() -> Validator.validateAttempts("0")).hasMessage("시도 횟수는 1 이상의 정수여야 합니다.");
        assertThatThrownBy(() -> Validator.validateAttempts("-1.34")).hasMessage("시도 횟수는 1 이상의 정수여야 합니다.");
    }
}
