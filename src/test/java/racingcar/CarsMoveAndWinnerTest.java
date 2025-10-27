package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.MoveDecider;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class CarsMoveAndWinnerTest {

    static class SequenceDecider implements MoveDecider {
        private final Deque<Boolean> seq;
        SequenceDecider(List<Boolean> booleans) {
            this.seq = new ArrayDeque<>(booleans);
        }
        @Override public boolean canMove() {
            if (seq.isEmpty()) throw new IllegalStateException("sequence exhausted");
            return seq.removeFirst();
        }
    }

    @Test
    @DisplayName("라운드마다 각 자동차를 한 번씩 이동시킨다")
    void moveOncePerRound() {
        Cars cars = Cars.fromCommaSeparated("pobi,woni,jun");
        cars.moveOnce(new SequenceDecider(List.of(true, true, false)));
        assertThat(cars.values()).extracting(Car::getDistance)
                .containsExactly(1, 1, 0);
        cars.moveOnce(new SequenceDecider(List.of(false, true, false)));
        assertThat(cars.values()).extracting(Car::getDistance)
                .containsExactly(1, 2, 0);
    }

    @Test
    @DisplayName("최종 우승자(최댓값 보유자)를 계산한다 - 단독 우승")
    void winnerSingle() {
        Cars cars = Cars.fromCommaSeparated("pobi,woni");
        cars.moveOnce(new SequenceDecider(List.of(true, false)));
        cars.moveOnce(new SequenceDecider(List.of(true, true)));
        assertThat(cars.winners()).extracting(Car::getName)
                .containsExactly("pobi");
    }

    @Test
    @DisplayName("공동 우승자를 계산한다")
    void winnerTie() {
        Cars cars = Cars.fromCommaSeparated("pobi,woni");
        cars.moveOnce(new SequenceDecider(List.of(true, true)));
        assertThat(cars.winners()).extracting(Car::getName)
                .containsExactlyInAnyOrder("pobi", "woni");
    }
}