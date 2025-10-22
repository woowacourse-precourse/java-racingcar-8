package racingcar.model.car;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class CarTest {
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"", " ", "\t", "\n"})
    void 빈_이름을_통해_생성할_경우_예외가_발생한다(String emptyName) {
        assertThatThrownBy(() -> Car.from(emptyName))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"aaabbb", "abcabcabc", "tooMuchLongName"})
    void 너무_긴_이름을_사용할_경우_예외가_발생한다(String longName) {
        assertThatThrownBy(() -> Car.from(longName))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
