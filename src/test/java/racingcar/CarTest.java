package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class CarTest {

    @ParameterizedTest
    @ValueSource(strings = {"  막스   ", "인규 ", "    리구"})
    void 이름_앞_뒤_공백_제거(String inputText) {
        Car car = Car.from(inputText);

        String displayed = car.toString();

        assertThat(displayed).isEqualTo(inputText.trim());
    }

    @Test
    void 이름이_5자를_초과하면_에러_발생() {
        String inputText = "막스베르스타펜";

        assertThatThrownBy(() -> Car.from(inputText))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "\t", " ", "  ", "\n", "\r", "\f"})
    void 이름이_비어있으면_에러_발생(String inputText) {
        assertThatThrownBy(() -> Car.from(inputText))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
