package racingcar;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.model.Car;
import racingcar.model.Racing;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarNameValidatorTest {

    @ParameterizedTest
    @ValueSource(strings = {"pobi", "woni", "jun"})
    void 정상적인_이름_테스트(String name) {
        assertThatCode(() -> new Car(name, 0)).doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(strings = {"toolong", "toolongname", "sixsix"})
    void 최대길이를_초과하는_이름_테스트(String name) {
        assertThatThrownBy(() -> new Car(name, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름은 5자를 넘을 수 없습니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "   "})
    void 공백_이름_테스트(String name) {
        assertThatThrownBy(() -> new Car(name, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름은 빈칸일 수 없습니다.");
    }

    @Test
    void 이름_중복_테스트() {
        List<Car> cars = List.of(
                new Car("pobi", 0),
                new Car("woni", 0),
                new Car("pobi", 0)
        );

        assertThatThrownBy(() -> new Racing(cars, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복된 이름이 있습니다.");
    }
}
