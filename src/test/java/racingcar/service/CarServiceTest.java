package racingcar.service;

import org.junit.jupiter.api.Test;
import racingcar.model.Car;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.exception.RacingcarException.BLANK_CAR_NAME;
import static racingcar.exception.RacingcarException.TOO_LONG_CAR_NAME;

class CarServiceTest {

    private final CarService carService = new CarService();

    @Test
    void 입력값을_리스트로_변환하고_빈_요소를_제거한다() {
        List<Car> cars = carService.parseCars("pobi,,woni,");

        assertThat(cars).extracting(Car::getName)
                .containsExactly("pobi", "woni");
    }

    @Test
    void 입력값이_비어있으면_예외가_발생한다() {
        String input = "";

        assertThatThrownBy(() -> carService.parseCars(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(BLANK_CAR_NAME.getMessage());
    }

    @Test
    void 입력값은_쉼표로만_구성될_수_없습니다() {
        String input = ",,,,,,,,";

        assertThatThrownBy(() -> carService.parseCars(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(BLANK_CAR_NAME.getMessage());
    }

    @Test
    void 입력값이_NULL이면_예외가_발생한다() {
        String input = null;

        assertThatThrownBy(() -> carService.parseCars(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(BLANK_CAR_NAME.getMessage());
    }

    @Test
    void 이름이_5자를_초과하면_예외가_발생한다() {
        String input = "pobi, woniwoni";
        assertThatThrownBy(() -> carService.parseCars(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(TOO_LONG_CAR_NAME.getMessage());
    }


}
