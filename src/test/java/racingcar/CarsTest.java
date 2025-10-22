package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

public class CarsTest {

    @Test
    void 문자열을_쉼표_기준으로_분리() {
        String userInput = "pobi,woni,jun";

        Cars cars = Cars.from(userInput);
        List<Car> carList = cars.getCars();

        assertThat(carList).hasSize(3);
        assertThat(carList).extracting(Car::getName)
                .containsExactly("pobi", "woni", "jun");

    }
}
