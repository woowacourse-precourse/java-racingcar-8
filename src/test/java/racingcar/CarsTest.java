package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Cars;
import racingcar.domain.MoveStrategy;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

// 테스트를 위한 Mock (Stub) 전략 클래스
class MockMoveStrategy implements MoveStrategy {
    private final boolean[] moveResults;
    private int index = 0;

    public MockMoveStrategy(boolean... moveResults) {
        this.moveResults = moveResults;
    }

    @Override
    public boolean isMovable() {
        if (index < moveResults.length) {
            return moveResults[index++];
        }
        return false; // 기본값
    }
}

class CarsTest {

    @Test
    @DisplayName("단독 우승자를 정확히 판별한다 (pobi)")
    void findWinners_ReturnsSingleWinner() {
        // given
        Cars cars = new Cars(List.of("pobi", "woni"));

        // Round 1: pobi(T), woni(F)
        cars.moveAll(new MockMoveStrategy(true, false));
        // Round 2: pobi(T), woni(F)
        cars.moveAll(new MockMoveStrategy(true, false));

        // Final: pobi: 2, woni: 0

        // when
        List<String> winners = cars.getWinnerNames();

        // then
        assertThat(winners).containsExactly("pobi");
    }

    @Test
    @DisplayName("공동 우승자를 정확히 판별한다 (pobi, jun)")
    void findWinners_ReturnsMultipleWinners() {
        // given
        Cars cars = new Cars(List.of("pobi", "woni", "jun"));

        // Round 1: pobi(T), woni(F), jun(T)
        cars.moveAll(new MockMoveStrategy(true, false, true));
        // Round 2: pobi(F), woni(F), jun(F)
        cars.moveAll(new MockMoveStrategy(false, false, false));
        // Round 3: pobi(T), woni(T), jun(T)
        cars.moveAll(new MockMoveStrategy(true, true, true));

        // Final: pobi: 2, woni: 1, jun: 2

        // when
        List<String> winners = cars.getWinnerNames();

        // then
        assertThat(winners).containsExactlyInAnyOrder("pobi", "jun");
    }
}