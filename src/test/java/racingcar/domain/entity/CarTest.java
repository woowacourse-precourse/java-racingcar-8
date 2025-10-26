package racingcar.domain.entity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CarTest {

    private static Car car;

    @BeforeEach
    public void setUp() {
        car = new Car("test");
    }

    @Test
    void 이름은_공백일_수_없다() {
        assertThrows(IllegalArgumentException.class, () -> new Car(" "));
    }

    @Test
    void 이름은_6자_이상일_수_없다() {
        assertThrows(IllegalArgumentException.class, () -> new Car("123456"));
    }

    @Test
    void 처음_위치는_0이다() {
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void move값이_false라면_변화_없음() {
        car.moveIf(false);
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void move값이_true라면_전진() {
        car.moveIf(true);
        assertThat(car.getPosition()).isEqualTo(1);
    }
}
