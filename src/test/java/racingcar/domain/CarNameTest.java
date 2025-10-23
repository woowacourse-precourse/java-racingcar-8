package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CarNameTest {
    @Test
    void 자동차_이름_객체_생성_확인() {
        CarName carName = new CarName("hwan2");
        assertThat(carName).isNotNull();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "hwan22"})
    void 자동차의_이름의_길이는_1이상_5이하여야_한다(String name) {
        assertThatThrownBy(() -> new CarName(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차의_이름은_공백일_수_없다() {
        assertThatThrownBy(() -> new CarName(" "))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
