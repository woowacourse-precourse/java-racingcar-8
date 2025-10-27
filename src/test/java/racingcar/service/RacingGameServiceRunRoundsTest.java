package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.*;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RacingGameServiceRunRoundsTest {

    static final class FakeSupplier implements RandomNumberSupplier {
        private final int[] values;
        private int idx = 0;
        FakeSupplier(int... values) { this.values = values; }
        @Override public int next0to9() { return values[idx++]; }
    }

    @Test
    @DisplayName("주어진 횟수만큼 라운드를 반복 실행하고 누적 위치를 반영한다")
    void runRounds_repeatsMultipleTimes() {
        // given
        Car pobi = new Car("pobi");
        Car jun = new Car("jun");
        Cars cars = Cars.of(List.of(pobi, jun));

        MovePolicy policy = new ThresholdMovePolicy();
        // 2회 반복: [pobi:4, jun:3] → [pobi:9, jun:0]
        RandomNumberSupplier supplier = new FakeSupplier(4,3, 9,0);

        RacingGameService service = new RacingGameServiceImpl();

        service.runRounds(cars, 2, supplier, policy);

        assertThat(pobi.position()).isEqualTo(2); // 첫 라운드 4→move, 두 번째 라운드 9→move
        assertThat(jun.position()).isEqualTo(0); // 두 번 모두 정지
    }
}
