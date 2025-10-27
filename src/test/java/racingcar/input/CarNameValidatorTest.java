package racingcar.input;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.exception.ErrorMessage;

class CarNameValidatorTest {
    @ParameterizedTest
    @ValueSource(strings = {"a", "car", "12345"})
    @DisplayName("자동차 이름이 1~5자이면 검증 성공")
    void validateValidCarNameLength(String carName) {
        assertDoesNotThrow(() -> CarNameValidator.validateLength(carName));
    }

    @Test
    @DisplayName("자동차 이름이 빈 문자열이면 예외 발생")
    void validateEmptyCarName() {
        assertThatThrownBy(() -> CarNameValidator.validateLength(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_CAR_NAME_LENGTH.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"123456", "toolong", "verylongname"})
    @DisplayName("자동차 이름이 5자를 초과하면 예외 발생")
    void validateTooLongCarName(String carName) {
        assertThatThrownBy(() -> CarNameValidator.validateLength(carName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_CAR_NAME_LENGTH.getMessage());
    }

    @Test
    @DisplayName("자동차 이름에 중복이 없으면 검증 성공")
    void validateNoDuplicateCarNames() {
        List<String> carNames = Arrays.asList("car1", "car2", "car3");
        assertDoesNotThrow(() -> CarNameValidator.validateDuplicate(carNames));
    }

    @Test
    @DisplayName("자동차 이름에 중복이 있으면 예외 발생")
    void validateDuplicateCarNames() {
        List<String> carNames = Arrays.asList("car1", "car2", "car1");
        assertThatThrownBy(() -> CarNameValidator.validateDuplicate(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.DUPLICATE_CAR_NAME.getMessage());
    }

    @Test
    @DisplayName("자동차 이름이 중복되면 예외 발생")
    void validateTwoDuplicateCarNames() {
        List<String> carNames = Arrays.asList("car1", "car1");
        assertThatThrownBy(() -> CarNameValidator.validateDuplicate(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.DUPLICATE_CAR_NAME.getMessage());
    }
}
