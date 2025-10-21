package racingcar.valid;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CarNameDuplicateValidatorTest {

    private final CarNameDuplicateValidator carNameDuplicateValidator = new CarNameDuplicateValidator();

    @DisplayName("자동차 이름 중 중복있으면 안된다.")
    @Test
    void duplicate_car_names_ThrownException() {
        // given
        List<String> names = List.of("car1", "car1", "car1");

        // when - then
        Assertions.assertThatThrownBy(() -> carNameDuplicateValidator.valid(names))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("자동차 이름이 중 중복이 없다.")
    @Test
    void duplicate_car_names_success() {
        // given
        List<String> names = List.of("car1", "car2", "car3");

        // when - then
        carNameDuplicateValidator.valid(names);
    }
}