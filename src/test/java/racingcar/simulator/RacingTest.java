package racingcar.simulator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

public class RacingTest {
    @Test
    void 레이싱_테스트(){
        Racing racing = new Racing();
        List<Integer> moved = racing.race(5, 3);
        assertEquals(3, moved.size());
        for (int move : moved) {
            assertTrue(move >= 0 && move <= 5);
        }
    }
}
