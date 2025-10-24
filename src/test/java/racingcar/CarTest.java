package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import racingcar.domain.Car;

import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {

    @DisplayName("Car는 이름과 초기 위치 0 으로 생성된다.")
    @ParameterizedTest
    @CsvSource(value = {"pobi", "woni", "test"})
    void create_car_with_name_and_zero_position(String name) {
        Car car = new Car(name);

        assertThat(car.getName()).isEqualTo(name);
        assertThat(car.getPosition()).isZero();
    }

    @DisplayName("랜덤 값이 4 이상이면 전진하고, 3 이하면 멈춘다.")
    @ParameterizedTest
    @CsvSource(value = {"4, 1", "9, 1", "3, 0", "0, 0", "1, 0"})
    void move_or_stop_based_on_randomNumber(int randomNumber, int expectedPosition) {
        Car car = new Car("pobi");

        car.move(randomNumber);

        assertThat(car.getPosition()).isEqualTo(expectedPosition);
    }
}
