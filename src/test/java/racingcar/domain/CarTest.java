package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class CarTest {

    @Test
    @DisplayName("초기 상태: 생성 시 위치는 0이고, 이름은 생성자 인자를 따른다")
    void initialState() {
        Car car = new Car("pobi");
        assertThat(car.name()).isEqualTo("pobi");
        assertThat(car.position()).isZero();
    }

    @Test
    @DisplayName("move() 한 번 호출 시 위치가 1 증가한다")
    void moveOnce() {
        Car car = new Car("pobi");
        car.move();
        assertThat(car.position()).isEqualTo(1);
    }

    @Test
    @DisplayName("move() 여러 번 호출 시 호출 횟수만큼 누적 증가한다")
    void moveMultipleTimes() {
        Car car = new Car("pobi");
        car.move();
        car.move();
        car.move();
        assertThat(car.position()).isEqualTo(3);
    }
}
