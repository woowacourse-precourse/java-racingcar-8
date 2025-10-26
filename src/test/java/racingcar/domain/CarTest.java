package racingcar.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 자동차_생성_테스트() {
        String carName = "pobi";

        Car car = new Car(carName);

        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @ParameterizedTest
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    void 무작위_값이_4_이상일_경우_전진(int randomNumber) {
        Car car = new Car("pobi");
        int initialPosition = car.getPosition();

        car.move(randomNumber);

        assertThat(car.getPosition()).isEqualTo(initialPosition + 1);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    void 무작위_값이_3_이하일_경우_정지(int randomNumber) {
        Car car = new Car("pobi");
        int initialPosition = car.getPosition();

        car.move(randomNumber);

        assertThat(car.getPosition()).isEqualTo(initialPosition);
    }

    @Test
    void 여러번_전진_테스트() {
        Car car = new Car("pobi");

        car.move(MOVING_FORWARD);
        car.move(MOVING_FORWARD);
        car.move(MOVING_FORWARD);

        assertThat(car.getPosition()).isEqualTo(3);
    }

    @Test
    void 전진_멈춤_반복_테스트() {
        Car car = new Car("pobi");

        car.move(MOVING_FORWARD);
        car.move(STOP);
        car.move(MOVING_FORWARD);
        car.move(STOP);

        assertThat(car.getPosition()).isEqualTo(2);
    }
}
