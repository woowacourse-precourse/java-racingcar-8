package racingcar.car;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

public class CarCreateTest {
    @Test
    void 이름의_길이가_5자를_초과하면_예외가_발생한다() {
        String input = "younghee";
        Assertions.assertThatThrownBy(()-> RandomAccelerateCar.create(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 빈값이_입력되면_예외가_발생한다() {
        String input = "";
        Assertions.assertThatThrownBy(() -> RandomAccelerateCar.create(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
