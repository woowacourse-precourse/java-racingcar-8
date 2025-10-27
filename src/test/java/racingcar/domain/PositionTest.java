package racingcar.domain;

import static org.assertj.core.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PositionTest {
    @Test
    void advance_increases_position_by_one() {
        Position p = Position.zero();
        Position after = p.advance();
        assertThat(after.value()).isEqualTo(1);
        assertThat(p.value()).isEqualTo(0); // 불변 확인
    }
}