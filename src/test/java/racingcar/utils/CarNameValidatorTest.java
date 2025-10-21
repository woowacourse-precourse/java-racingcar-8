package racingcar.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatCode;

class CarNameValidatorTest {

    @Test
    @DisplayName("정상적인 자동차 이름 입력 시 예외가 발생하지 않는다")
    void validCarNames() {
        assertThatCode(() ->
                CarNameValidator.validateCarNames(List.of("pobi", "woni", "jun"))
        ).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("자동차 이름이 비어 있으면 예외 발생")
    void emptyInput_throwsException() {
        assertThatThrownBy(() ->
                CarNameValidator.validateCarNames(List.of())
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어 있습니다");
    }

    @Test
    @DisplayName("자동차가 1대 이하이면 예외 발생")
    void lessThanTwoCars_throwsException() {
        assertThatThrownBy(() ->
                CarNameValidator.validateCarNames(List.of("pobi"))
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("최소 2대 이상");
    }

    @Test
    @DisplayName("자동차 이름에 공백이 있으면 예외 발생")
    void blankName_throwsException() {
        assertThatThrownBy(() ->
                CarNameValidator.validateCarNames(List.of("pobi", "", "jun"))
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백");
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외 발생")
    void overFiveLetters_throwsException() {
        assertThatThrownBy(() ->
                CarNameValidator.validateCarNames(List.of("pobi", "junhee"))
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하만");
    }
}
