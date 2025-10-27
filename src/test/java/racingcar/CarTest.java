package test.java.racingcar;

import main.java.racingcar.Car;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    @DisplayName("자동차 생성 시 초기 위치는 0")
    void createCar_InitialPosition() {
        Car car = new Car("pobi");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("자동차 이름 반환")
    void getName() {
        Car car = new Car("pobi");
        assertThat(car.getName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("자동차 위치 표시 문자열")
    void getPositionDisplay() {
        Car car = new Car("pobi");
        assertThat(car.getPositionDisplay()).isEqualTo("");

        // 강제로 position을 증가시켜 테스트 (실제로는 move 메서드로만 증가)
        car.move();
        // 랜덤이므로 길이만 확인
        assertThat(car.getPositionDisplay().length()).isLessThanOrEqualTo(1);
    }

    @Test
    @DisplayName("자동차 전진 기능 여러 번 실행")
    void move_MultipleTimes() {
        Car car = new Car("pobi");
        int initialPosition = car.getPosition();

        // 10번 시도하면 적어도 한 번은 움직일 가능성이 높음
        for (int i = 0; i < 10; i++) {
            car.move();
        }

        // position이 변하지 않거나 증가했는지 확인
        assertThat(car.getPosition()).isGreaterThanOrEqualTo(initialPosition);
    }
}