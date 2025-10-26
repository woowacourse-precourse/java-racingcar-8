package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WinnerCalculatorTest {

    @DisplayName("가장 많이 전진한 자동차를 우승자로 선정한다")
    @Test
    void findSingleWinner() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        car1.move(4);
        car1.move(5);
        car2.move(3);

        WinnerCalculator calculator = new WinnerCalculator();
        List<String> winners = calculator.findWinners(Arrays.asList(car1, car2));

        assertThat(winners).containsExactly("pobi");
    }

    @DisplayName("동일한 위치의 자동차가 여러 대 있으면 공동 우승자로 선정한다")
    @Test
    void findMultipleWinners() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Car car3 = new Car("jun");
        car1.move(4);
        car1.move(5);
        car2.move(4);
        car2.move(5);
        car3.move(3);

        WinnerCalculator calculator = new WinnerCalculator();
        List<String> winners = calculator.findWinners(Arrays.asList(car1, car2, car3));

        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni");
    }

    @DisplayName("모든 자동차가 같은 위치에 있으면 모두 우승자다")
    @Test
    void findAllWinners() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Car car3 = new Car("jun");

        WinnerCalculator calculator = new WinnerCalculator();
        List<String> winners = calculator.findWinners(Arrays.asList(car1, car2, car3));

        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni", "jun");
    }
}

