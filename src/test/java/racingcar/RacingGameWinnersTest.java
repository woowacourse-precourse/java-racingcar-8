package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RacingGameWinnersTest {

    static class FixedGen implements NumberGenerator {
        private final int[] seq; private int i = 0;
        FixedGen(int... seq) { this.seq = seq; }
        @Override public int next() { return seq[i++]; }
    }

    @Test
    @DisplayName("N라운드 후 최종 우승자 목록을 반환한다(공동 우승 가능)")
    void winners_after_n_rounds() {
        List<Car> cars = Arrays.asList(new Car("pobi"), new Car("woni"), new Car("jun"));
        // 라운드 2회, 차 3대 → 숫자 6개
        // R1: pobi=4(이동), woni=3(정지), jun=9(이동)
        // R2: pobi=0(정지), woni=4(이동), jun=1(정지)
        NumberGenerator gen = new FixedGen(4,3,9, 0,3,1);
        MovementRule rule = new DefaultMovementRule();

        RacingGame game = new RacingGame(cars, gen, rule);
        game.run(2);
        List<String> winners = game.winners(); // ← 아직 없음 → 빨간 실패 정상

        assertThat(winners).containsExactly("pobi", "jun"); // 둘 다 position=1 (공동 우승)
    }
}
