package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import racingcar.model.vo.Position;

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

    @Test
    void 위차_값_1씩_증가() {
        // given
        Position position = new Position(1);

        // when
        Position actual = position.increase();

        // then
        assertThat(actual.value()).isEqualTo(2);
    }

    @Test
    void 다른_값_보다_작은_경우_음수_반환() {
        // given
        Position position = new Position(3);
        Position otherPosition = new Position(5);

        // expected
        assertThat(position.compareTo(otherPosition)).isLessThan(0);
    }

    @Test
    void 포지션_비교_같은_경우_0_반환() {
        // given
        Position position = new Position(5);
        Position otherPosition = new Position(5);

        // expected
        assertThat(position).isEqualByComparingTo(otherPosition);
    }

    @Test
    void 포지션_비교_큰_경우_양수_반환() {
        // given
        Position position = new Position(7);
        Position otherPosition = new Position(5);

        // expected
        assertThat(position.compareTo(otherPosition)).isGreaterThan(0);
    }
}
