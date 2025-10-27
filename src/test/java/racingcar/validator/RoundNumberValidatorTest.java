package racingcar.validator;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class RoundNumberValidatorTest {

    @ParameterizedTest(name = "\"{0}\"와 같이 숫자가 아닌 경우 예외 발생")
    @DisplayName("라운드 횟수에 숫자가 아닌 다른 문자열 입력 테스트")
    @ValueSource(strings = {"alpha", "하나", " 1 4"})
    void validateNonNumericInputTest(String invalidRoundNumber) {
        assertThatThrownBy(() -> RoundNumberValidator.validate(invalidRoundNumber))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("시도 횟수는 숫자로만 이루어져야합니다.");
    }

    @ParameterizedTest(name = "\"{0}\"와 같이 음수인 경우 예외 발생")
    @DisplayName("라운드 횟수 음수 입력 테스트")
    @ValueSource(strings = {"0", "-125", "-12623", "-1"})
    void validateNegativeOrZeroNumberTest(String lowerThanOneRoundNumber) {
        assertThatThrownBy(() -> RoundNumberValidator.validate(lowerThanOneRoundNumber))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("레이싱 라운드 숫자는 1이상이어야 합니다.");
    }

}