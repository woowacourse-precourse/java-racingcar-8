package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

public class CarTest {

    @Test
    void 자동차_전진() {
        Car car = new Car("pobi");
        car.moveForward();
        assertThat(car.getCurrentPosition()).isEqualTo(1);
    }

    @Test
    void 이름이_5자_초과일_경우_예외처리() {
        String name = "pobiiii";
        assertThatThrownBy(() -> new Car(name)).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 5자를 초과할 수 없습니다.");
    }

    @Test
    void 이름이_공백일_경우_예외처리() {
        String name = "";
        assertThatThrownBy(() -> new Car(name)).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 공백일 수 없습니다.");
    }
}
