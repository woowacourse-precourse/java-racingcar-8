package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CarsTest {

    Cars cars;

    @BeforeEach
    void setUp() {
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car java = new Car("java");
        cars = new Cars(pobi, woni, java);
    }

    @Test
    @DisplayName("여러 자동차들을 관리할 수 있다")
    void create_cars() {
        Assertions.assertThat(cars.size()).isEqualTo(3);
    }

    @Test
    @DisplayName("모든 자동차들이 한 번에 전진할 수 있다")
    void cars_moveAll() {
        cars.moveAll(() -> true);

        Assertions.assertThat(cars.getPositions()).isEqualTo(List.of(1, 1, 1));
    }
}
