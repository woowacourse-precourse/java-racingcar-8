package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PositionTest {
    @Test
    void 정수로_위치_생성() {
        // given
        int input = 1;

        // when
        Position position = new Position(input);

        // expected
        assertThat(position.value()).isEqualTo(1);
    }
}
