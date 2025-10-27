package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RacingRoundTest {

    // 테스트 전용 가짜 공급자
    static final class FakeSupplier implements RandomNumberSupplier {
        private final int[] values;
        private int idx = 0;

        FakeSupplier(int... values) {
            this.values = values;
        }

        @Override
        public int next0to9() {
            if (idx >= values.length) throw new IllegalStateException("no more values");
            return values[idx++];
        }
    }

    @Test
    @DisplayName("라운드 실행: 각 Car에 난수 1회 적용, 임계값(>=4)일 때만 전진")
    void playOneRound_deterministic() {
        Car pobi = new Car("pobi");
        Car jun  = new Car("jun");
        Cars cars = Cars.of(List.of(pobi, jun));

        MovePolicy policy = new ThresholdMovePolicy();
        RandomNumberSupplier supplier = new FakeSupplier(4, 3); // pobi:4 이동, jun:3 정지

        RacingRound.play(cars, supplier, policy);

        assertThat(pobi.position()).isEqualTo(1);
        assertThat(jun.position()).isEqualTo(0);
    }

    @Test
    @DisplayName("라운드 실행: 다른 케이스(9,0)도 검증")
    void playOneRound_anotherCase() {
        Car pobi = new Car("pobi");
        Car jun  = new Car("jun");
        Cars cars = Cars.of(List.of(pobi, jun));

        MovePolicy policy = new ThresholdMovePolicy();
        RandomNumberSupplier supplier = new FakeSupplier(9, 0); // pobi:9 이동, jun:0 정지

        RacingRound.play(cars, supplier, policy);

        assertThat(pobi.position()).isEqualTo(1);
        assertThat(jun.position()).isEqualTo(0);
    }
}
