package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void position_NegativeValue() {
        assertThatThrownBy(() -> new Position(-1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("위치 값은 0보다 커야 합니다");
    }

    @Test
    void move() {
        Position position = new Position(0);

        Position movedPosition = position.move();

        assertThat(movedPosition.position()).isEqualTo(1);
    }

    @ParameterizedTest
    @CsvSource({
            "20, 3, 1",
            "20, 20, 0",
            "3, 20, -1"
    })
    void compareTo(int thisPosition, int otherPosition, int expected) {
        Position thisInstance = new Position(thisPosition);
        Position otherInstance = new Position(otherPosition);

        int result = thisInstance.compareTo(otherInstance);

        assertThat(result).isEqualTo(expected);
    }

    @ValueSource(ints = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9})
    @ParameterizedTest
    void position_Success(int value) {
        assertDoesNotThrow(() -> new Position(value));
    }

    @Test
    void equalsTest() {
        Position position = new Position(0);
        Position samePosition = new Position(0);
        Position diffposition = new Position(1);

        assertThat(position.equals(samePosition)).isTrue();
        assertThat(position.equals(diffposition)).isFalse();
    }
}