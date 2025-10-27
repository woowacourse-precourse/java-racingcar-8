package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class CarTest {

    @Test
    void 차의_이름이_5자이하인_경우_성공_테스트() {
        Car car = new Car("abe12");

        assertThat(car).isNotNull();
    }

    @Test
    void 차의_이름이_5자_초과인_경우_에러_테스트(){
        String wrongName = "aek 156#";

        assertThatThrownBy(() -> new Car(wrongName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자를 넘기만 안됩니다.");

    }

    @Test
    void 차의_이름과_이동거리_저장_성공_테스트(){
        Car car = new Car("abe12");

        assertThat(car.getCarName()).isEqualTo("abe12");
        assertThat(car.getMoving()).isEqualTo(0);
    }

    @Test
    void 차의_이동거리_증가_성공_테스트(){
        Car car = new Car("efw5");
        car.addMoving();

        assertThat(car.getMoving()).isEqualTo(1);
    }
}
