package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    @DisplayName("자동차 생성: 이름이 잘 저장되고, 초기 위치는 0이다")
    void createCar() {
        String carName = "insu";

        Car car = new Car(carName);

        assertThat(car.getName()).isEqualTo("insu");
        assertThat(car.getStateCount()).isEqualTo(0);
        assertThat(car.getState()).isEqualTo("");
    }

    @Test
    @DisplayName("전진: move에 4를 입력하면 stateCount가 1 증가한다")
    void moveForward() {
        Car car = new Car("insu");

        car.move(4);

        assertThat(car.getStateCount()).isEqualTo(1);
        assertThat(car.getState()).isEqualTo("-");
    }

    @Test
    @DisplayName("전진: move에 9를 입력하면 stateCount가 1 증가한다")
    void moveForward_Max() {
        Car car = new Car("insu");

        car.move(9);

        assertThat(car.getStateCount()).isEqualTo(1);
    }

    @Test
    @DisplayName("정지: move에 3을 입력하면 stateCount가 변하지 않는다 (0)")
    void stop() {
        Car car = new Car("insu");

        car.move(3);

        assertThat(car.getStateCount()).isEqualTo(0);
    }

    @Test
    @DisplayName("정지: move에 0을 입력하면 stateCount가 변하지 않는다 (0)")
    void stop_Min() {
        Car car = new Car("insu");

        car.move(0);

        assertThat(car.getStateCount()).isEqualTo(0);
    }

    @Test
    @DisplayName("누적 이동: 전진과 정지를 반복했을 때 stateCount가 정확히 누적된다")
    void cumulativeMove() {
        Car car = new Car("insu");

        car.move(5);
        car.move(2);
        car.move(9);
        car.move(0);
        car.move(4);

        assertThat(car.getStateCount()).isEqualTo(3);
        assertThat(car.getState()).isEqualTo("---");
    }
}