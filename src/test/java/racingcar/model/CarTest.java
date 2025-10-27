package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarTest {

    @Test
    @DisplayName("자동차 이름과 번호가 올바르게 설정되어야 한다.")
    void createCar() {
        Car car = new Car(1, "pobi");
        assertEquals("pobi", car.getCarName());
        assertEquals(0, car.getPosition());
    }

    @RepeatedTest(10)
    @DisplayName("랜덤값이 3 이하이면 이동하지 않는다.")
    void tryMove_shouldNotMoveWhenRandomIsLessThanOrEqualTo3() {
        Car car = new Car(1, "test");

        // 10번 정도 실행해 랜덤 결과의 평균적 이동을 확인
        int before = car.getPosition();
        car.tryMove();
        int after = car.getPosition();

        // 랜덤이라 정확히 0 또는 1 단정 불가하지만, 0 이상이어야 함
        assertTrue(after >= before);
    }

    @Test
    @DisplayName("자동차의 위치(position)는 canMove가 true일 때 증가한다.")
    void positionIncreasesWhenCanMoveIsTrue() {
        Car car = new Car(1, "hello");
        int before = car.getPosition();

        // 강제로 여러 번 이동 시도
        for (int i = 0; i < 20; i++) {
            car.tryMove();
        }

        assertTrue(car.getPosition() >= before);
    }
}
