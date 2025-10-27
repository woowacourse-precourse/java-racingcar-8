package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.model.CarFactory;

import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class RaceControllerTest {

    @Test
    @DisplayName("CarList 생성 테스트")
    void carListTest() {
        List<String> carString = List.of("pobi", "woni");
        List<Car> carList = CarFactory.createCars(carString);

        assertThat(carList).hasSize(2);
        assertThat(carList.getFirst().getName()).isEqualTo("pobi");
    }
}
