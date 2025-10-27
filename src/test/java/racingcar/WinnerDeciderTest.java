package racingcar;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class WinnerDeciderTest {

    @Test
    void 우승자_한명_찾기() {
        assertRandomNumberInRangeTest(
                () -> {
                    List<Car> cars = new ArrayList<>();
                    Car pobi = new Car("pobi");
                    Car woni = new Car("woni");

                    pobi.move();

                    cars.add(pobi);
                    cars.add(woni);

                    WinnerDecider decider = new WinnerDecider();
                    List<String> winners = decider.findWinners(cars);

                    assertThat(winners).containsExactly("pobi");
                },
                4
        );
    }

    @Test
    void 우승자_여러명_찾기() {
        assertRandomNumberInRangeTest(
                () -> {
                    List<Car> cars = new ArrayList<>();
                    Car pobi = new Car("pobi");
                    Car woni = new Car("woni");

                    pobi.move();
                    woni.move();

                    cars.add(pobi);
                    cars.add(woni);

                    WinnerDecider decider = new WinnerDecider();
                    List<String> winners = decider.findWinners(cars);

                    assertThat(winners).contains("pobi", "woni");
                },
                4, 4
        );
    }
}