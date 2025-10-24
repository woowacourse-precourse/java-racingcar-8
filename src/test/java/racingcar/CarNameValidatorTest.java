package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import racingcar.utils.CarNameValidator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarNameValidatorTest {

    @DisplayName("정상적인 이름 목록은 분리되어 반환된다.")
    @Test
    void validate_validNames_success() {
        String input = "pobi,woni,jun";
        List<String> names = CarNameValidator.validateAndSplit(input);

        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @DisplayName("이름이 5자를 초과하면 예외가 발생한다.")
    @ValueSource(strings = {"pobi,woonizz", "abcdef,car"})
    @ParameterizedTest
    void validate_nameOverFiveCharacters_exceptionThrown(String input) {
        assertThatThrownBy(() -> CarNameValidator.validateAndSplit(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하만 가능");
    }

    @DisplayName("빈 문자열이나 공백을 입력하면 예외가 발생한다.")
    @ValueSource(strings = {"", " "})
    @ParameterizedTest
    void validate_emptyOrBlankInput_exceptionThrown(String input) {
        assertThatThrownBy(() -> CarNameValidator.validateAndSplit(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("입력된 자동차 이름이 없습니다");
    }

    @DisplayName("쉼표(,)로 인해 이름이 비어있으면 예외가 발생한다.")
    @ValueSource(strings = {"pobi,,jun", ",woni,jun", "pobi,woni,"})
    @ParameterizedTest
    void validate_emptyNameDueToComma_exceptionThrown(String input) {
        assertThatThrownBy(() -> CarNameValidator.validateAndSplit(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백이거나 비어있을 수 없습니다");
    }

    @DisplayName("중복된 이름이 있으면 예외가 발생한다.")
    @ValueSource(strings = {"pobi,woni,pobi", "car,car,car"})
    @ParameterizedTest
    void validate_duplicateName_exceptionThrown(String input) {
        assertThatThrownBy(() -> CarNameValidator.validateAndSplit(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복될 수 없습니다");
    }
}
