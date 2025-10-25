package racingcar.server.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class MovableTest {
    @ParameterizedTest
    @CsvSource({
            "4",
            "9"
    })
    @DisplayName("isMovable: 4 이상이면 움직일 수 있다.")
    void isMovable_can_move(int position) {
        Movable movableMock = new SpyTestMovable();
        // When
        boolean canMove = movableMock.isMovable(position);

        // Then
        assertThat(canMove).isTrue();
    }

    @ParameterizedTest
    @CsvSource({
            "-1",
            "0",
            "1",
            "2",
            "3"
    })
    @DisplayName("isMovable: 3 이하이면 움직일 수 없다.")
    void isMovable_cannot_move(int position) {
        // Given
        Movable movableMock = new SpyTestMovable();

        // When
        boolean cannotMove = movableMock.isMovable(position);

        // Then
        assertThat(cannotMove).isFalse();
    }

    @Test
    @DisplayName("move: 움직일 수 있는 값(4 이상)일 때, position이 1 증가한다.")
    void move_success() {
        // Given
        Position currentPosition = new Position(5);
        Movable movableMock = new SpyTestMovable(currentPosition);

        movableMock.move(5);

        assertThat(currentPosition.getValue()).isEqualTo(6);
    }

    @Test
    @DisplayName("move: 움직일 수 없는 값(3 이하)일 때, position은 변하지 않는다.")
    void move_fail() {
        // Given
        Position currentPosition = new Position(5);
        Movable movableMock = new SpyTestMovable(currentPosition);

        // When
        movableMock.move(3);

        // Then
        assertThat(currentPosition.getValue()).isEqualTo(5);
    }
}
