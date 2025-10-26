package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PositionTest {
    @Test
    @DisplayName("초기 위치 값이 올바르게 저장된다")
    void create_position() {
        Position position = new Position(0);
        assertEquals(0, position.value());
    }

    @Test
    @DisplayName("move() 호출 시 위치가 1 증가한다")
    void move_increase_by_one() {
        Position position = new Position(0);

        Position moved = position.move();

        assertEquals(1, moved.value());
    }

    @Test
    @DisplayName("move() 호출 시 새로운 Position 객체가 반환된다")
    void move_returns_new_instance() {
        Position position = new Position(0);

        Position moved = position.move();

        assertEquals(1, moved.value());
        assertEquals(0, position.value());
    }
}
