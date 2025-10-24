package racingcar;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.model.Car;
import racingcar.model.Racing;

public class RoundCountValidatorTest {

    @ParameterizedTest
    @ValueSource(ints = {1, 5, 10, 100})
    void 정상적인_라운드수_테스트(int roundCount) {
        Car car = new Car("pobi", 0);

        assertThatCode(() -> new Racing(List.of(car), roundCount)).doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, -100})
    void 양의_정수가_아닌_경우(int roundCount) {
        Car car = new Car("pobi", 0);

        assertThatThrownBy(() -> new Racing(List.of(car), roundCount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("라운드 수가 양의 정수가 아닙니다.");
    }
}
