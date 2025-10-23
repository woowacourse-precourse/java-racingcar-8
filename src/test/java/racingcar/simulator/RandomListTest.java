package racingcar.simulator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

public class RandomListTest {
    @Test
    void 랜덤_배열_반환() {
        List<Integer> moveList = RandomList.getList(3);
        assertEquals(3, moveList.size(), "리스트 크기가 3이어야 합니다.");
        for (int move : moveList) {
            assertTrue(move > 0 && move < 9);
        }
    }
}
