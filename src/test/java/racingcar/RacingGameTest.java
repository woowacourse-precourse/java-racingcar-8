package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RacingGameTest {

    // 고정 시퀀스 제너레이터 (테스트용)
    static class FixedGen implements NumberGenerator {
        private final int[] seq;
        private int idx = 0;
        FixedGen(int... seq) { this.seq = seq; }
        @Override public int next() { return seq[idx++]; }
    }

    @Test
    @DisplayName("한 라운드: 4 이상만 전진한다 (pobi만 전진)")
    void one_round_moves_only_when_rule_allows() {
        List<Car> cars = Arrays.asList(new Car("pobi"), new Car("woni"));
        NumberGenerator gen = new FixedGen(4, 3);       // pobi=4(전진), woni=3(정지)
        MovementRule rule = new DefaultMovementRule();

        RacingGame game = new RacingGame(cars, gen, rule);  // 아직 없음 → 빨간 실패 정상
        game.runOneRound();

        assertThat(cars.get(0).getPosition()).isEqualTo(1); // pobi
        assertThat(cars.get(1).getPosition()).isEqualTo(0); // woni
    }
}
