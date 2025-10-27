package racingcar.domain;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    @DisplayName("이름은 1~5자 범위")
    void nameLength() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Car("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(new Car("pobi").name()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("movable=true면 한 칸 전진")
    void moveIf() {
        Car car = new Car("pobi");
        car.moveIf(true);
        assertThat(car.position()).isEqualTo(1);
        car.moveIf(false);
        assertThat(car.position()).isEqualTo(1);
    }
}
