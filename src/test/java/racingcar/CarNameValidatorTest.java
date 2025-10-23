package racingcar;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.validator.CarNameValidator;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarNameValidatorTest {

    @Test
    void 정상적인_이름_테스트() {
        List<Car> cars = List.of(
                new Car("pobi", 0),
                new Car("woni", 0),
                new Car("jun", 0)
        );

        assertThatCode(() -> CarNameValidator.validateLength(cars)).doesNotThrowAnyException();
        assertThatCode(() -> CarNameValidator.validateBlank(cars)).doesNotThrowAnyException();
    }

    @Test
    void 최대길이를_초과하는_이름_테스트() {
        List<Car> cars = List.of(
                new Car("pobi", 0),
                new Car("toolong", 0),
                new Car("jun", 0)
        );

        assertThatThrownBy(() -> CarNameValidator.validateLength(cars))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름은 5자를 넘을 수 없습니다.");
    }

    @Test
    void 공백_이름_테스트() {
        List<Car> cars = List.of(
                new Car("pobi", 0),
                new Car(" ", 0),
                new Car("jun", 0)
        );

        assertThatThrownBy(() -> CarNameValidator.validateBlank(cars))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름은 빈칸일 수 없습니다.");
    }

    @Test
    void 빈_문자열_이름_테스트() {
        List<Car> cars = List.of(new Car("", 0));

        assertThatThrownBy(() -> CarNameValidator.validateBlank(cars))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름은 빈칸일 수 없습니다.");
    }
}
