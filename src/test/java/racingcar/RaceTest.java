package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.view.RaceOutputView;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class RaceTest {

    @Test
    @DisplayName("레이스 우승자 판별 테스트")
    void raceWinnerTest() {
        Car car1 = new Car("Pobi");
        Car car2 = new Car("Crong");
        Car car3 = new Car("Woni");

        for(int i = 0; i < 4; i++) {
            car1.move(5);
            car2.move(3);
            car3.move(5);
        }

        List<Car> carList = List.of(car1, car2, car3);
        assertThat(RaceOutputView.getWinnersNames(carList))
                .isEqualTo("Pobi, Woni");
    }
}
