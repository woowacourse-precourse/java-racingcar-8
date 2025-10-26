package racingcar.model;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarNameValidatorTest {

    @DisplayName("자동차 이름이 유효하면 예외가 발생하지 않는다")
    @Test
    void should_pass_when_namesAreValid() {
        // given
        List<String> names = List.of("pobi", "woni");

        // when & then
        CarNameValidator.validate(names);
    }

    @DisplayName("자동차 이름이 null이면 예외가 발생한다")
    @Test
    void should_throwException_when_nameIsNull() {
        // given
        List<String> names = new ArrayList<>();
        names.add("pobi");
        names.add(null);

        // when & then
        assertThatThrownBy(() -> CarNameValidator.validate(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백인 아닌");
    }

    @DisplayName("자동차 이름이 빈 값이면 예외가 발생한다")
    @Test
    void should_throwException_when_nameIsEmpty() {
        // given
        List<String> names = List.of("", "a", "b");

        // when & then
        assertThatThrownBy(() -> CarNameValidator.validate(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백인 아닌");
    }

    @DisplayName("자동차 이름이 공백이면 예외가 발생한다")
    @Test
    void should_throwException_when_nameIsBlank() {
        // given
        List<String> names = List.of("pobi", "   ");

        // when & then
        assertThatThrownBy(() -> CarNameValidator.validate(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백인 아닌");
    }

    @DisplayName("자동차 이름이 중복되면 예외가 발생한다")
    @Test
    void should_throwException_when_namesAreDuplicate() {
        // given
        List<String> names = List.of("pobi", "pobi");

        // when & then
        assertThatThrownBy(() -> CarNameValidator.validate(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복될 수 없습니다");
    }
}
