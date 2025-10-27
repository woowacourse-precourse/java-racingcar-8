package racingcar.model;

import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CarsTest {
    @Test
    void 차_그룹이_잘_만들어지는지() {
        // Given
        SoftAssertions softly = new SoftAssertions();
        List<String> carNames = List.of("a", "b", "c", "d");

        // When
        Cars cars = new Cars(carNames);
        List<Car> carRepository = cars.getCarRepository();

        // Then
        softly.assertThat(carRepository.size()).isEqualTo(carNames.size());
        for (int i = 0; i < carNames.size(); i++) {
            softly.assertThat(carRepository.get(i).getName())
                    .isEqualTo(carNames.get(i));
        }
        softly.assertAll();
    }
}
