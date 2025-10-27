package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class CarTest{

    @Test
    @DisplayName("자동차 이름 길이 제한테스트")
    void nameLengthTest() {
        assertThatThrownBy(() -> new Car("steven"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 5자 이하이어야 합니다.");
    }

    @Test
    @DisplayName("자동차 전진 테스트")
    void moveTest() {
        Car car = new Car("max");
        car.move(4);
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("자동차 정지 테스트")
    void stopTest() {
        Car car = new Car("max");
        car.move(3);
        assertThat(car.getPosition()).isEqualTo(0);
    }
}
