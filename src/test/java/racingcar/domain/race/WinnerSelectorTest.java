package racingcar.domain.race;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.car.Car;

class WinnerSelectorTest {

    @Test
    @DisplayName("단독 우승자가 선택된다")
    void selectSingleWinner() {
        Car aCar = Car.of("a");
        Car bCar = Car.of("b");
        List<Car> cars = List.of(aCar, bCar);

        RaceResult result = new RaceResult();
        aCar.move(5);
        result.recordRound(cars);
        aCar.move(5);
        result.recordRound(cars);

        var winners = new WinnerSelector().selectWinners(result);
        assertThat(winners).containsExactly("a"); // a만 2칸 전진
    }

    @Test
    @DisplayName("공동 우승자가 선택된다")
    void selectMultipleWinners() {
        Car aCar = Car.of("a");
        Car bCar = Car.of("b");
        List<Car> cars = List.of(aCar, bCar);

        RaceResult result = new RaceResult();
        aCar.move(5);
        bCar.move(5);
        result.recordRound(cars);

        var winners = new WinnerSelector().selectWinners(result);
        assertThat(winners).containsExactlyInAnyOrder("a", "b");
    }
}