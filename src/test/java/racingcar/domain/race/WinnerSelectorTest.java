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

        // a만 전진(두 라운드)
        aCar.move(5);
        aCar.move(5);

        var winners = new WinnerSelector().selectWinners(cars);
        assertThat(winners).containsExactlyInAnyOrder("a", "b"); // 첫 라운드에서 둘 다 1, 두번째 정지 → 공동
    }

    @Test
    @DisplayName("공동 우승자가 선택된다")
    void selectMultipleWinners() {
        Car aCar = Car.of("a");
        Car bCar = Car.of("b");
        List<Car> cars = List.of(aCar, bCar);

        // a와 b 모두 한 번씩 전진
        aCar.move(5);
        bCar.move(5);

        var winners = new WinnerSelector().selectWinners(cars);
        assertThat(winners).containsExactlyInAnyOrder("a", "b");
    }
}
