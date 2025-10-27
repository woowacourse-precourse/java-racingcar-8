package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("WinnerJudge")
class WinnerJudgeTest {

    @Test
    @DisplayName("가장 멀리 이동한 자동차가 하나일 경우 그 자동차만 우승자로 반환한다")
    void SingleWinnerReturned() {
        // given
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car jun = new Car("jun");

        moveNTimes(pobi, 3);
        moveNTimes(woni, 5);
        moveNTimes(jun, 2);

        WinnerJudge winnerJudge = new WinnerJudge(List.of(pobi, woni, jun));

        // when
        List<String> winners = winnerJudge.findWinners();

        // then
        assertThat(winners).containsExactly("woni");
    }

    @Test
    @DisplayName("가장 멀리 이동한 자동차가 여러 대일 경우 모두 우승자로 반환한다")
    void MultipleWinnersReturned() {
        // given
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car jun = new Car("jun");

        moveNTimes(pobi, 5);
        moveNTimes(woni, 5);
        moveNTimes(jun, 3);

        WinnerJudge winnerJudge = new WinnerJudge(List.of(pobi, woni, jun));

        // when
        List<String> winners = winnerJudge.findWinners();

        // then
        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni");
    }

    private void moveNTimes(Car car, int n) {
        IntStream.range(0, n).forEach(i -> car.move());
    }
}
