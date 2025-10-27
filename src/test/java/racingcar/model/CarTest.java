package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarTest {

    @Test
    @DisplayName("초기 상태: position은 0이고 name은 생성자 값이다")
    void constructor_initialPosition_zero() {
        Car car = new Car("pobi");

        assertEquals(0, car.getPosition());
        assertEquals("pobi", car.getName());
    }

    @Test
    @DisplayName("이동 임계값 미만(0~3) 입력 시 전진하지 않는다")
    void moveIfPossible_doesNotMove_belowThreshold() {
        Car car = new Car("pobi");

        car.moveIfPossible(0);
        car.moveIfPossible(1);
        car.moveIfPossible(2);
        car.moveIfPossible(3);

        assertEquals(0, car.getPosition());
    }

    @Test
    @DisplayName("이동 임계값(4) 이상 입력 시 전진한다")
    void moveIfPossible_moves_atOrAboveThreshold() {
        Car car = new Car("pobi");

        car.moveIfPossible(4); // 이동
        assertEquals(1, car.getPosition());

        car.moveIfPossible(9); // 이동
        assertEquals(2, car.getPosition());
    }

    @Test
    @DisplayName("여러 입력 시 4 이상인 입력 개수만큼 누적 전진한다")
    void moveIfPossible_cumulative_movesCounted() {
        Car car = new Car("pobi");
        int[] inputs = {5, 2, 8, 3, 4, 0, 7};

        for (int n : inputs) {
            car.moveIfPossible(n);
        }

        assertEquals(4, car.getPosition());
    }
}
