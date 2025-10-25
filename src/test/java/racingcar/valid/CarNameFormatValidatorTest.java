package racingcar.valid;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.valid.input.CarNameFormatValidator;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarNameFormatValidatorTest {

    private final CarNameFormatValidator carNameFormatValidator = new CarNameFormatValidator();

    @DisplayName("자동차 이름이 5자 초과하면 안된다.")
    @Test
    void carName_max_length_exceeded_ThrownException() {
        // given
        String carName = "taeCar";

        // when -  then
        assertThatThrownBy(() -> carNameFormatValidator.valid(carName))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("자동차 이름이 5자 이상이 아니다.")
    @Test
    void carName_length_success() {
        // given
        String carName = "car1";

        // when - then
        carNameFormatValidator.valid(carName);
    }
}