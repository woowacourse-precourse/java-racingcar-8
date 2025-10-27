package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.domain.value.CarName;

class CarTest {

    @Test
    @DisplayName("자동차를 생성하면 위치는 0이다")
    void createCar() {
        // given
        CarName name = new CarName("pobi");

        // when
        Car car = new Car(name);

        // then
        assertThat(car.name()).isEqualTo("pobi");
        assertThat(car.positionValue()).isEqualTo(0);
    }

    @ParameterizedTest
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    @DisplayName("랜덤 값이 4 이상이면 전진한다")
    void tryMoveWithMovingForward(int random) {
        // given
        Car car = new Car(new CarName("pobi"));

        // when
        car.tryMove(random);

        // then
        assertThat(car.positionValue()).isEqualTo(1);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    @DisplayName("랜덤 값이 3 이하면 정지한다")
    void tryMoveWithStop(int random) {
        // given
        Car car = new Car(new CarName("pobi"));

        // when
        car.tryMove(random);

        // then
        assertThat(car.positionValue()).isEqualTo(0);
    }

    @Test
    @DisplayName("여러 번 전진할 수 있다")
    void tryMoveMultipleTimes() {
        // given
        Car car = new Car(new CarName("pobi"));

        // when
        car.tryMove(4); // 전진
        car.tryMove(5); // 전진
        car.tryMove(2); // 정지
        car.tryMove(7); // 전진

        // then
        assertThat(car.positionValue()).isEqualTo(3);
    }

    @Test
    @DisplayName("자동차 이름을 조회할 수 있다")
    void getName() {
        // given
        Car car = new Car(new CarName("woni"));

        // when
        String name = car.name();

        // then
        assertThat(name).isEqualTo("woni");
    }
}