package racingcar.model.vo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PositionTest {

    @Test
    @DisplayName("increase는 새로운 Position을 변환하며 값이 1증가한다")
    void increaseReturnNewPositionTest() {
        // given
        Position position = Position.zero();

        // when
        Position increased = position.increase();

        // then
        assertThat(increased).isEqualTo(Position.of(1));
        assertThat(position).isEqualTo(Position.zero());
        assertThat(increased).isNotSameAs(position);
    }

}