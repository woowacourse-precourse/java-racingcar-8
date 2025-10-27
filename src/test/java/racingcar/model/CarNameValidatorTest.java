package racingcar.model;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarNameValidatorTest {

    @DisplayName("유효한 자동차 이름이면 예외가 발생하지 않는다")
    @Test
    void shouldPass_whenNamesAreValid() {
        // given
        List<String> names = List.of("pobi", "woni");

        // when & then
        CarNameValidator.validate(names);
    }

    @DisplayName("자동차 이름이 null이면 예외가 발생한다")
    @Test
    void shouldThrowException_whenNameIsNull() {
        // given
        List<String> names = new ArrayList<>();
        names.add("pobi");
        names.add(null);

        // when & then
        assertThatThrownBy(() -> CarNameValidator.validate(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백이 아닌");
    }

    @DisplayName("자동차 이름이 빈값이면 예외가 발생한다")
    @Test
    void shouldThrowException_whenNameIsEmpty() {
        // given
        List<String> names = List.of("", "a", "b");

        // when & then
        assertThatThrownBy(() -> CarNameValidator.validate(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백이 아닌");
    }

    @DisplayName("자동차 이름이 공백 문자열이면 예외가 발생한다")
    @Test
    void shouldThrowException_whenNameIsBlank() {
        // given
        List<String> names = List.of("pobi", "   ");

        // when & then
        assertThatThrownBy(() -> CarNameValidator.validate(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백이 아닌");
    }

    @DisplayName("자동차 이름이 중복되면 예외가 발생한다")
    @Test
    void shouldThrowException_whenNamesAreDuplicate() {
        // given
        List<String> names = List.of("pobi", "pobi");

        // when & then
        assertThatThrownBy(() -> CarNameValidator.validate(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복될 수 없습니다");
    }
}
