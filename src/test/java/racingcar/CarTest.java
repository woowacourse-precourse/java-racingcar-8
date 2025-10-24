package racingcar;

import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarTest{

    @Test
    void 자동차_입력없음_예외_테스트() {
        assertThatThrownBy(() -> Car.buildCar(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차_공백_예외_테스트() {
        assertThatThrownBy(() -> Car.buildCar(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 공백일 수 없습니다.");
    }

    @Test
    void 자동차_이름_길이초과_예외_테스트() {
        assertThatThrownBy(() -> Car.buildCar("elizedo"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 5자 이하만 가능합니다.");
    }



}
