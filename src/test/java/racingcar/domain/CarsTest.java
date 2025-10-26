package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class CarsTest {
    @Test
    @DisplayName("Cars 생성 시 자동차 리스트가 비어있으면 예외 발생")
    void createEmptyCarsShouldThrowException() {
        assertThatThrownBy(() -> new Cars(List.of()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("모든 자동차 이동")
    void moveAllCars() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Cars cars = new Cars(List.of(car1, car2));

        cars.moveAll(List.of(4, 3));

        assertThat(car1.getPosition()).isEqualTo(1);
        assertThat(car2.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("최종 우승자 계산")
    void getWinners() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Car car3 = new Car("jun");

        car1.move(5);
        car2.move(5);
        car3.move(3);

        Cars cars = new Cars(List.of(car1, car2, car3));

        assertThat(cars.getWinners())
                .containsExactlyInAnyOrder("pobi", "woni");
    }
}
