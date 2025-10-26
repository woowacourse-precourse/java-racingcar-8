package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class CarNameTest {
    private static final String VALID_NAME = "KIA";
    private static final String TOO_LONG_NAME = "HYUNDAI";
    private static final String BLANK_NAME = "";

    @Test
    void Name에_저장된_이름이_같으면_같은_객체로_처리한다() {
        CarName carName = CarName.from(VALID_NAME);
        assertThat(carName).isEqualTo(CarName.from(VALID_NAME));
    }

    @Test
    void 이름이_6자_이상이면_예외를_던진다() {
        assertThatThrownBy(() -> CarName.from(TOO_LONG_NAME))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("이름은 5자 이하여야 합니다");
    }

    @Test
    void 이름이_공백이면_예외를_던진다() {
        assertThatThrownBy(() -> CarName.from(BLANK_NAME))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("이름은 공백일 수 없습니다");
    }
}
