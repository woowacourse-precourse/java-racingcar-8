package racingcar.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarNameTest {

    @ParameterizedTest
    @ValueSource(strings = {"a", "pobi", "abcde"})
    void 정상적으로_자동차_이름을_생성한다(String name) {
        CarName carName = new CarName(name);

        assertThat(carName.getName()).isEqualTo(name);
    }

    @Test
    void 자동차_이름이_null이면_예외가_발생한다() {
        String name = null;

        assertThatThrownBy(() -> new CarName(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차_이름이_빈_문자열이면_예외가_발생한다() {
        String name = "";

        assertThatThrownBy(() -> new CarName(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차_이름이_공백만_있으면_예외가_발생한다() {
        String name = "   ";

        assertThatThrownBy(() -> new CarName(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차_이름이_5자를_초과하면_예외가_발생한다() {
        String name = "pobiii";

        assertThatThrownBy(() -> new CarName(name))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
