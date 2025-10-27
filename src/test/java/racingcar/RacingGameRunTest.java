package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RacingGameRunTest {

    // 고정 시퀀스 제너레이터: 라운드 수 × 자동차 수 만큼 숫자 제공
    static class FixedGen implements NumberGenerator {
        private final int[] seq;
        private int idx = 0;
        FixedGen(int... seq) { this.seq = seq; }
        @Override public int next() { return seq[idx++]; }
    }

    @Test
    @DisplayName("N라운드 실행: 각 라운드마다 4 이상만 전진 (최종 위치 확인)")
    void run_n_rounds() {
        List<Car> cars = Arrays.asList(new Car("pobi"), new Car("woni"));

        // 3라운드용 시퀀스(각 라운드에 차 2대 → 숫자 6개)
        // R1: pobi=4(이동),  woni=3(정지)
        // R2: pobi=9(이동),  woni=9(이동)
        // R3: pobi=0(정지),  woni=4(이동)
        NumberGenerator gen = new FixedGen(4, 3, 9, 9, 0, 4);
        MovementRule rule = new DefaultMovementRule();

        RacingGame game = new RacingGame(cars, gen, rule);
        game.run(3); // ← 아직 없음 → 빨간 실패가 정상

        assertThat(cars.get(0).getPosition()).isEqualTo(2); // pobi
        assertThat(cars.get(1).getPosition()).isEqualTo(2); // woni
    }
}
