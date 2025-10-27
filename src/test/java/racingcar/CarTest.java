package racingcar;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    void 자동차_생성_테스트() {
        Car car = new Car("pobi");

        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getStatus()).isEqualTo(0);
    }

    @Test
    void 자동차_이동_테스트() {
        Car car = new Car("pobi");
        int initialStatus = car.getStatus();

        for (int i = 0; i < 10; i++) {
            car.move();
        }

        assertThat(car.getStatus()).isGreaterThanOrEqualTo(initialStatus);
    }

    @Test
    void toString_초기_상태_테스트() {
        Car car = new Car("pobi");

        assertThat(car.toString()).isEqualTo("pobi : ");
    }

    @Test
    void toString_이동_후_테스트() {
        Car car = new Car("pobi");

        for (int i = 0; i < 100; i++) {
            car.move();
        }

        int status = car.getStatus();
        String expected = "pobi : " + "-".repeat(status);
        assertThat(car.toString()).isEqualTo(expected);
    }
}
