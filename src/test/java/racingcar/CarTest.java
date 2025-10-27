package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

import static org.assertj.core.api.Assertions.*;

public class CarTest {

    @Test
    @DisplayName("move() 호출 시 위치가 1 증가한다")
    void moveIncrementsDistance() {
        Car car = new Car("pobi");
        car.move();
        assertThat(car.getDistance()).isEqualTo(1);
    }

    @Test
    @DisplayName("이름이 같으면 같은 자동차로 간주한다 (equals/hashCode)")
    void equalityByName() {
        Car a = new Car("pobi");
        Car b = new Car("pobi");
        assertThat(a).isEqualTo(b);
        assertThat(a.hashCode()).isEqualTo(b.hashCode());
    }

    @Test
    @DisplayName("빈 이름/과도한 길이는 예외가 발생한다")
    void nameValidation() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Car("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}