package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class DetermineWinnersTest {

    private final RacingGameService service = new RacingGameServiceImpl();

    @Test
    @DisplayName("단독 우승: 최대 position을 가진 자동차 한 대를 반환한다")
    void singleWinner() {
        Car pobi = new Car("pobi"); pobi.move(); pobi.move(); // pos 2
        Car woni = new Car("woni");                            // pos 0
        Car jun  = new Car("jun");  jun.move();                // pos 1

        Cars cars = Cars.of(List.of(pobi, woni, jun));

        List<String> winners = service.determineWinners(cars);

        assertThat(winners).containsExactly("pobi");
    }

    @Test
    @DisplayName("공동 우승: 최대 position이 같은 자동차들을 입력 순서대로 모두 반환한다")
    void multipleWinnersTie() {
        Car pobi = new Car("pobi"); pobi.move(); pobi.move(); // pos 2
        Car woni = new Car("woni"); woni.move(); woni.move(); // pos 2
        Car jun  = new Car("jun");                            // pos 0

        Cars cars = Cars.of(List.of(pobi, woni, jun));

        List<String> winners = service.determineWinners(cars);

        // 입력 순서 보존: pobi, woni
        assertThat(winners).containsExactly("pobi", "woni");
    }

    @Test
    @DisplayName("모든 자동차가 0일 때는 전부 공동 우승으로 본다 (입력 순서 보존)")
    void allZeroPositions_allWinners() {
        Cars cars = Cars.of(List.of(new Car("a"), new Car("b"), new Car("c")));

        List<String> winners = service.determineWinners(cars);

        assertThat(winners).containsExactly("a", "b", "c");
    }
}
