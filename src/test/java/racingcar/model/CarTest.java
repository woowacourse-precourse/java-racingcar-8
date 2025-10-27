package racingcar.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {
    @Test
    void createCar_test() {
        Car car = Car.createCar("pobi");

        assertThat(car).isInstanceOf(Car.class);
    }

    @Test
    void getName_test() {
        Car car = Car.createCar("pobi");

        assertThat(car.getName()).isEqualTo("pobi");
    }

    @Test
    void getPosition_test() {
        Car car = Car.createCar("pobi");

        assertThat(car.getPosition()).isEqualTo(0);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    void move_stop_test(int randomValue) {
        Car car = Car.createCar("pobi");

        car.move(randomValue);

        assertThat(car.getPosition()).isEqualTo(0);
    }

    @ParameterizedTest
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    void move_forward_test(int randomValue) {
        Car car = Car.createCar("pobi");

        car.move(randomValue);

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void multiple_move_test() {
        Car car = Car.createCar("pobi");

        car.move(5);  // 전진 (position: 1)
        car.move(2);  // 정지 (position: 1)
        car.move(8);  // 전진 (position: 2)
        car.move(0);  // 정지 (position: 2)
        car.move(4);  // 전진 (position: 3)

        assertThat(car.getPosition()).isEqualTo(3);
    }
}