package test.domain;

import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

import static org.assertj.core.api.Assertions.*;

public class CarTest {
    @Test
    void 자동차_이름_5자_초과시_예외() {
        assertThatThrownBy(() -> new Car("abcdef"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하");
    }

    @Test
    void 자동차_이름_빈값_예외() {
        assertThatThrownBy(() -> new Car(" "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void toString_출력_형식_확인() {
        Car car = new Car("pobi");
        assertThat(car.toString()).isEqualTo("pobi : ");
        car.move(); // 실제로 랜덤이므로 테스트에서는 Mock 처리 필요
    }
}
