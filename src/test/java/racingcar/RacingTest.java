package racingcar;

import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.model.Racing;

public class RacingTest {

    @Test
    void 전체_라운드_테스트() {
        Racing racing = Racing.fromInput("pobi,woni,jun", "5");

        for (int i = 0; i < racing.getRoundCount(); i++) {
            racing = racing.playRound();
        }
        List<Car> cars = racing.getCars();
        Assertions.assertTrue(cars.get(0).getMoveCount() >= 0 && cars.get(0).getMoveCount() <= 5);
        Assertions.assertTrue(cars.get(1).getMoveCount() >= 0 && cars.get(1).getMoveCount() <= 5);
        Assertions.assertTrue(cars.get(2).getMoveCount() >= 0 && cars.get(2).getMoveCount() <= 5);
    }
}
