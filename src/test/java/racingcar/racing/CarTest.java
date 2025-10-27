package racingcar.racing;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    void 자동차_생성_테스트() {
        Car car = Car.createCar("pobi");

        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getStatus()).isEqualTo(0);
    }

    @Test
    void 자동차_이동_테스트() {
        Car car = Car.createCar("pobi");
        int initialStatus = car.getStatus();

        String moveResult = "";
        for (int i = 0; i < 10; i++) {
            moveResult = car.move();
        }

        assertThat(car.getStatus()).isGreaterThanOrEqualTo(initialStatus);
        assertThat(moveResult).isEqualTo(car.toString());
        assertThat(moveResult).startsWith("pobi : ");
    }

    @Test
    void toString_초기_상태_테스트() {
        Car car = Car.createCar("pobi");

        assertThat(car.toString()).isEqualTo("pobi : ");
    }

    @Test
    void toString_이동_후_테스트() {
        Car car = Car.createCar("pobi");

        for (int i = 0; i < 100; i++) {
            car.move();
        }

        int status = car.getStatus();
        String expected = "pobi : " + "-".repeat(status);
        assertThat(car.toString()).isEqualTo(expected);
    }
}
