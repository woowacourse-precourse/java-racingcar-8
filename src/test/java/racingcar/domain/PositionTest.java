package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class PositionTest {

    @Test
    @DisplayName("위치 0으로 생성")
    void createPositionZero() {
        Position position = new Position(0);
        assertThat(position.getValue()).isEqualTo(0);
        assertThat(position.getDisplayString()).isEqualTo("");
    }

    @Test
    @DisplayName("위치 3으로 생성")
    void createPositionThree() {
        Position position = new Position(3);
        assertThat(position.getValue()).isEqualTo(3);
        assertThat(position.getDisplayString()).isEqualTo("---");
    }

    @Test
    @DisplayName("위치 이동")
    void movePosition() {
        Position position = new Position(2);
        Position movedPosition = position.move();
        
        assertThat(movedPosition.getValue()).isEqualTo(3);
        assertThat(movedPosition.getDisplayString()).isEqualTo("---");
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -10, -100})
    @DisplayName("음수 위치 생성 시 예외 발생")
    void createPositionWithNegativeValue(int value) {
        assertThatThrownBy(() -> new Position(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("위치는 0 이상이어야 합니다.");
    }

    @Test
    @DisplayName("위치 동등성 비교")
    void positionEquality() {
        Position position1 = new Position(3);
        Position position2 = new Position(3);
        Position position3 = new Position(4);

        assertThat(position1).isEqualTo(position2);
        assertThat(position1).isNotEqualTo(position3);
        assertThat(position1.hashCode()).isEqualTo(position2.hashCode());
    }
}
