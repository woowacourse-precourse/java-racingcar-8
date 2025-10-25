package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {

    /**
     * RacingGame은 Car의 move()를 호출하는지 테스트해야 하므로,
     * move() 호출 횟수를 기록하는 Spy Car를 사용합니다.
     */
    class SpyCar extends Car {
        int moveCallCount = 0;

        SpyCar(String name) {
            super(name);
        }

        @Override
        public void move(MoveStrategy moveStrategy) {
            // 실제 로직 대신 호출 횟수만 기록
            moveCallCount++;
        }
    }

    @DisplayName("runRound 호출 시 모든 Car의 move 메서드가 1회씩 호출된다")
    @Test
    void runRound_callsMoveOnAllCars() {
        // given
        SpyCar pobi = new SpyCar("pobi");
        SpyCar woni = new SpyCar("woni");
        List<Car> cars = Arrays.asList(pobi, woni);
        MoveStrategy strategy = () -> true; // 어떤 전략이든 상관없음

        RacingGame game = new RacingGame(cars, strategy);

        // when
        game.runRound();

        // then
        // 각 SpyCar의 moveCallCount가 1인지 확인
        assertThat(pobi.moveCallCount).isEqualTo(1);
        assertThat(woni.moveCallCount).isEqualTo(1);

        // when
        game.runRound(); // 한 번 더 실행

        // then
        assertThat(pobi.moveCallCount).isEqualTo(2); // 2회가 되어야 함
        assertThat(woni.moveCallCount).isEqualTo(2);
    }
}