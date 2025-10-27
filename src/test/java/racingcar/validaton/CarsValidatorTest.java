package racingcar.validaton;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.CarFactory;
import racingcar.validation.CarsValidator;
import racingcar.validation.Validator;

public class CarsValidatorTest {
    private static Validator<List<Car>> validator = new CarsValidator();

    @Test
    void 차_1대_이하면_예외() {
        String testName = "faker";

        List<Car> cars = new ArrayList<>(
                Arrays.asList(CarFactory.createCar(testName))
        );

        assertThatThrownBy(() -> validator.validate(cars))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차는 2대 이상 입력해주세요.");
    }
}