package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CarTest {
    @Test
    @DisplayName("이동 가능하면 전진한다")
    void move_whenMovable_thenForward() {
        Car car = new Car("pobi");
        car.move(new StubMoveStrategy(true));
        assertEquals(1, car.getPosition());
    }

    @Test
    @DisplayName("이동 불가능하면 정지한다")
    void move_whenNotMovable_thenStay() {
        Car car = new Car("pobi");
        car.move(new StubMoveStrategy(false));
        assertEquals(0, car.getPosition());
    }
}
