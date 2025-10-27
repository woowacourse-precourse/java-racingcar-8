package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

public class CarFactoryTest {
    private final InputParser parser = new InputParser();
    private final CarFactory factory = new CarFactory(parser);

    @Test
    void 입력에_맞는_자동차_생성() {

        String input = "pobi,woni,jun";

        List<Car> cars = factory.buildCars(input);

        assertThat(cars).hasSize(3);
        assertThat(cars.get(0).getName()).isEqualTo("pobi");
        assertThat(cars.get(1).getName()).isEqualTo("woni");
        assertThat(cars.get(2).getName()).isEqualTo("jun");
    }
}
