package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    @DisplayName("자동차를 정상적으로 생성할 수 있다")
    void 자동차_생성() {
        String name = "테스트1";

        Car car = new Car(name);

        assertThat(car.getName()).isEqualTo(name);
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("자동차가 전진하면 위치가 증가한다")
    void 자동차_전진() {
        String name = "테스트1";

        Car car = new Car(name);
        car.move();

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("자동차의 이름은 null이 될 수 없다")
    void 이름_null_검증() {
        String name = null;

        assertThatThrownBy(() -> new Car(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("자동차의 이름은 빈 문자열이 될 수 없다")
    void 이름_빈문자열_검증() {
        String name = "";

        assertThatThrownBy(() -> new Car(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("자동차의 이름이 5자를 초과할 수 없다")
    void 이름_5자_초과_검증() {
        String name = "여섯글자이름";

        assertThatThrownBy(() -> new Car(name))
                .isInstanceOf(IllegalArgumentException.class);
    }
}