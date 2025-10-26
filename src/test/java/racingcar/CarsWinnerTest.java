package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Cars;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Cars: 최댓값 계산/ 검증")
public class CarsWinnerTest {

    @Test
    @DisplayName("차량들의 위치 중 최댓값을 계산한다")
    void calculatesMaxPosition() {
        Cars cars = new Cars(List.of("pobi", "woni", "jun"));

        // pobi:2, woni:1, jun:2
        cars.getCarList().get(0).moveFront(true);
        cars.getCarList().get(0).moveFront(true);
        cars.getCarList().get(1).moveFront(true);
        cars.getCarList().get(2).moveFront(true);
        cars.getCarList().get(2).moveFront(true);

        assertThat(cars.maxPosition()).isEqualTo(2);
    }
}
