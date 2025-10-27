package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PositionTest {

    @Test
    @DisplayName("Position은 0으로 초기화되어야 한다.")
    void position_Is_Initialized_To_Zero() {

        Position position = new Position();
        Position zeroPosition = new Position();

        assertThat(position.isSameAs(zeroPosition)).isTrue();
    }

    @Test
    @DisplayName("move() 메서드는 새로운 Position 객체를 반환해야 한다.")
    void move_Returns_New_Position() {
        Position initialPosition = new Position();

        Position movedPosition = initialPosition.move();

        assertThat(initialPosition).isNotSameAs(movedPosition);
        assertThat(movedPosition.isGreaterThan(initialPosition)).isTrue();
    }

    @Test
    @DisplayName("Position은 불변이어야 한다 (move 호출 후에도 기존 객체는 변하지 않음)")
    void position_Is_Immutable() {
        Position initialPosition = new Position();
        Position zeroPosition = new Position(); // 0 값을 가진 비교 대상

        initialPosition.move();

        assertThat(initialPosition.isSameAs(zeroPosition)).isTrue();
    }
}
