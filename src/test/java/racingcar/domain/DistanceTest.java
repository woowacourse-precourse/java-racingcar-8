package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class DistanceTest {
    private static final int DEFAULT_DISTANCE = 0;
    private static final int INCREASED_DISTANCE = 1;

    @Test
    void Diatance에_저장된_숫자가_같으면_같은_객체로_처리한다() {
        Distance distance = Distance.from(DEFAULT_DISTANCE);
        assertThat(distance).isEqualTo(Distance.from(DEFAULT_DISTANCE));
    }

    @Test
    void increase메서드를_실행하면_거리가_1_증가한다() {
        Distance distance = Distance.from(DEFAULT_DISTANCE);
        distance.increase();
        assertThat(distance).isEqualTo(Distance.from(INCREASED_DISTANCE));
    }
}
