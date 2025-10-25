package racingcar.model.vo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.exception.CarNameLengthExceededException;
import racingcar.model.exception.CarNameNotAlphabeticException;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarNameTest {
    @Test
    @DisplayName("자동차 이름이 5자 이상이면 CarNameLengthExceededException을 던진다")
    void invalidLengthCarNameTest() {
        // given
        String carName = "abcdef";
        // when //then
        assertThatThrownBy(() -> CarName.of(carName))
                .isInstanceOf(CarNameLengthExceededException.class);
    }

    @Test
    @DisplayName("자동차 이름이 알파벳이 아니면 CarNameNotAlphabeticException을 던진다")
    void carNameNotAlphabeticTest() {
        // given
        String carName = "12345";
        // when
        // then
        assertThatThrownBy(() -> CarName.of(carName))
                .isInstanceOf(CarNameNotAlphabeticException.class);
    }

}