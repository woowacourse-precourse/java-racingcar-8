package racingcar;

import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

import static org.assertj.core.api.Assertions.*;

public class InputValidateTest {

    @Test
    void 자동차_이름_길이가_5자_초과시_예외 () {
        // Given
        String input = "teslaa";

        // When, Then
        assertThatThrownBy(() -> new Car(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
