package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @DisplayName("자동차 생성 시 이름이 저장된다")
    @Test
    void createCarWithName() {
        Car car = new Car("pobi");

        assertThat(car.getName()).isEqualTo("pobi");
    }

    @DisplayName("자동차 생성 시 초기 위치는 0이다")
    @Test
    void createCarWithInitialPosition() {
        Car car = new Car("pobi");

        assertThat(car.getPosition()).isEqualTo(0);
    }

    @DisplayName("랜덤 값이 4 이상이면 자동차가 전진한다")
    @Test
    void moveCarWhenRandomValueIsGreaterOrEqualThan4() {
        Car car = new Car("pobi");

        car.move(4);

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @DisplayName("랜덤 값이 4 미만이면 자동차가 정지한다")
    @Test
    void stopCarWhenRandomValueIsLessThan4() {
        Car car = new Car("pobi");

        car.move(3);

        assertThat(car.getPosition()).isEqualTo(0);
    }

    @DisplayName("자동차가 여러 번 전진하면 위치가 누적된다")
    @Test
    void moveCarMultipleTimes() {
        Car car = new Car("pobi");

        car.move(4);
        car.move(5);
        car.move(9);

        assertThat(car.getPosition()).isEqualTo(3);
    }
}

