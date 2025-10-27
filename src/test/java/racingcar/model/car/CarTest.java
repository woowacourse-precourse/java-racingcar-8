package racingcar.model.car;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class CarTest {
    private static final String DEFAULT_CAR_NAME = "name";

    @Test
    void 이름을_통해_생성한다() {
        // given
        String name = "car";

        // when
        Car car = Car.from(name);

        // then
        assertThat(car.getName()).isEqualTo(name);
    }

    @Test
    void 전진_거리는_0인_상태로_생성된다() {
        // when
        Car car = Car.from(DEFAULT_CAR_NAME);

        // then
        assertThat(car.getForwardDistance()).isEqualTo(0);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t", "\n"})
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
