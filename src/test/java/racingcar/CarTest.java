package racingcar;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarTest {

    @Test
    void 정상적인_자동차_이름으로_생성() {
        Car car = new Car("pobi");

        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "  "})
    void 빈_이름으로_생성시_예외_발생(String name) {
        assertThatThrownBy(() -> new Car(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있을 수 없습니다");
    }

    @Test
    void 이름이_5자를_초과하면_예외_발생() {
        assertThatThrownBy(() -> new Car("pobiii"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1자 이상 5자 이하");
    }

    @Test
    void null_이름으로_생성시_예외_발생() {
        assertThatThrownBy(() -> new Car(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있을 수 없습니다");
    }

    @Test
    void 자동차_이동() {
        Car car = new Car("pobi");
        car.move();

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 공백이_포함된_이름도_trim_처리() {
        Car car = new Car(" pobi ");

        assertThat(car.getName()).isEqualTo(" pobi ");
    }
}
