package racingcar.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;
import racingcar.exception.ErrorMessage;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class PositionTest {

    @Test
    void 음수_위치로_생성시_예외가_발생한다() {
        int invalidPosition = -1;
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Position(invalidPosition);
        });
        assertEquals(ErrorMessage.POSITION_LESS_THAN_ZERO, exception.getMessage());
    }

    @Test
    void compareTo는_위치값을_정확히_비교한다() {
        Position position0 = new Position();
        Position position1 = new Position(1);
        Position anotherPosition1 = new Position(1);

        assertTrue(position0.compareTo(position1) < 0); // 작음(-1)
        assertEquals(0, position1.compareTo(anotherPosition1)); // 같음(0)
        assertTrue(position1.compareTo(position0) > 0); // 큼(1)
    }

}