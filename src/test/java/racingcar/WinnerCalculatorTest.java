package racingcar;

import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.WinnerCalculator;

import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class WinnerCalculatorTest {

    @Test
    void 최대_위치를_가진_차량이_단독_우승자일_때_정상반환() {
        Car pobi = new Car("pobi");
        Car jun = new Car("jun");
        jun.move();
        List<String> winners = WinnerCalculator.calculateWinner(List.of(pobi, jun));
        assertThat(winners).containsExactly("jun");
    }
}
