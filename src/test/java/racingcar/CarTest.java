package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {

    @Test
    @DisplayName("전진 조건(랜덤값이 4 이상)일 때 자동차가 이동한다")
    void move_whenNumberIsGreaterThanOrEqualToFour() {
        Car car = new Car("pobi");
        car.move(4);
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("멈춤 조건(랜덤값이 3 이하)일 때 자동차는 정지한다")
    void notMove_whenNumberIsLessThanFour() {
        Car car = new Car("pobi");
        car.move(3);
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("여러 번 전진하면 누적된 위치가 정상적으로 반영된다")
    void accumulatePosition_whenMoveMultipleTimes() {
        Car car = new Car("jun");
        car.move(5);
        car.move(9);
        assertThat(car.getPosition()).isEqualTo(2);
    }
}
