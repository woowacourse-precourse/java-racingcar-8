package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinnerFinderTest {

    private final WinnerFinder winnerFinder = new WinnerFinder();

    @Test
    @DisplayName("가장 멀리 이동한 자동차 1명을 우승자로 반환한다")
    void 단독_우승자_판별() {
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car jun = new Car("jun");

        pobi.move();
        pobi.move();
        jun.move();

        List<String> winners = winnerFinder.findWinners(List.of(pobi, woni, jun));

        assertThat(winners).containsExactly("pobi");
    }

    @Test
    @DisplayName("공동 우승자가 있는 경우 모든 우승자를 반환한다")
    void 공동_우승자_판별() {
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car jun = new Car("jun");

        pobi.move();
        woni.move();

        List<String> winners = winnerFinder.findWinners(List.of(pobi, woni, jun));

        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni");
    }
    
}
