package racingcar.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    @DisplayName("자동차는 처음 위치가 0이다")
    void 초기_위치() {
        Car car = new Car(CarName.from("sia"));

        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("자동차는 이름을 반환한다")
    void 이름_반환() {
        Car car = new Car(CarName.from("lion"));

        assertThat(car.getName()).isEqualTo("lion");
    }

    @Test
    @DisplayName("랜덤값이 4 이상이면 전진한다")
    void 전진() {
        assertRandomNumberInRangeTest(() -> {
            Car car = new Car(CarName.from("sia"));

            car.move();

            assertThat(car.getPosition()).isEqualTo(1);
        }, 4);
    }

    @Test
    @DisplayName("랜덤값이 3 이하면 정지한다")
    void 정지() {
        assertRandomNumberInRangeTest(() -> {
            Car car = new Car(CarName.from("korea"));

            car.move();

            assertThat(car.getPosition()).isEqualTo(0);
        }, 3);
    }
}