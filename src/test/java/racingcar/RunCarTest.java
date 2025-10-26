package racingcar;

import org.junit.jupiter.api.Test;
import racingcar.controller.RacingCarController;
import racingcar.model.RacingCar;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RunCarTest {

    RacingCarController controller = new RacingCarController();

    @Test
    void 가장멀리간자동차_승리횟수추가(){
        // given
        RacingCar car1 = new RacingCar("pobi");
        RacingCar car2 = new RacingCar("woni");
        controller.cars = List.of(car1, car2);

        // when
        controller.goGame();

        // then
        int max = Math.max(car1.getWinNumber(), car2.getWinNumber());
        assertTrue(max > 0);
    }

}
