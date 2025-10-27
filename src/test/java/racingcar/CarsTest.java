package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CarsTest {

    @Test
    @DisplayName("여러 자동차들을 관리할 수 있다")
    void create_cars() {
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car java = new Car("java");
        Cars cars = new Cars(pobi, woni, java);

        Assertions.assertThat(cars.size()).isEqualTo(3);
    }
}
