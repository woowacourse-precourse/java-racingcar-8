package racingcar.model;

import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CarsTest {
    @Test
    void 차_그룹이_잘_만들어지는지() {
        // given
        SoftAssertions softly = new SoftAssertions();
        List<String> carNames = List.of("a", "b", "c", "d");

        // when
        Cars cars = new Cars(carNames);
        List<Car> carRepository = cars.getCarRepository();

        // then
        softly.assertThat(carRepository.size()).isEqualTo(carNames.size());
        for (int i = 0; i < carNames.size(); i++) {
            softly.assertThat(carRepository.get(i).getName())
                    .isEqualTo(carNames.get(i));
        }
        softly.assertAll();
    }
}
