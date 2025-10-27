package racingcar.model;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarsTest {

    @Test
    @DisplayName("자동차들 생성")
    void createCars() {
        List<String> carNames = List.of("young", "pobi");
        Cars cars = Cars.fromNames(carNames);

        assertThat(cars.getNames()).containsExactly("young", "pobi");
        assertThat(cars.getPositions()).containsExactly(0, 0);
    }

    @Test
    @DisplayName("예외 - 중복 이름으로 자동차들 생성")
    void createCarsWithDuplicateName() {
        List<String> carNames = List.of("young", "pobi", "young");

        assertThatThrownBy(() -> Cars.fromNames(carNames))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
