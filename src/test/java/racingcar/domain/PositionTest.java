package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PositionTest {
    @Test
    void 위치_객체_생성_확인() {
        Position position = new Position();
        assertThat(position.getCount()).isEqualTo(0);
    }

    @Test
    void 위치_전진_확인() {
        Position position = new Position();
        assertThat(position.moveForward().getCount()).isEqualTo(1);
    }
}
