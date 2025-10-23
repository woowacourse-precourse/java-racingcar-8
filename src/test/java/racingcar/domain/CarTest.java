package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class CarTest {

    @Test
    void 이름이_5자를_초과하면_에러_발생() {
        String inputText = "막스베르스타펜";

        assertThatThrownBy(() -> new Car(inputText))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "\t", " ", "  ", "\n", "\r", "\f"})
    void 이름이_비어있으면_에러_발생(String inputText) {
        assertThatThrownBy(() -> new Car(inputText))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차_이름으로_Car_생성() {
        String carName = "막스";

        Car car = new Car(carName);

        assertThat(car.getName()).isEqualTo(carName);
    }
}
