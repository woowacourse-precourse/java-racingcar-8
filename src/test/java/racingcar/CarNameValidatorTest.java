package racingcar;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.model.Car;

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
}
