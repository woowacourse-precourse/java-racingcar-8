package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class CarTest {

    @Test
    @DisplayName("자동차 이름이 정상 범위면 객체 생성 성공")
    void 자동차_정상_생성(){
        Car car = new Car("pobi");
        assertThat(car.getName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("자동자 이름이 1~5자가 아니면 예외 발생")
    void 자동차_이름_길이_예외(){
        assertThatThrownBy(() -> new Car("supercar"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 1~5자여야 합니다.");
    }

    @Test
    @DisplayName("자동차가 전진하면 위치가 1 증가")
    void 자동차_전진(){
        Car car = new Car("pobi");
        car.increasePosition();
        assertThat(car.getPosition()).isEqualTo(1);
    }
}
