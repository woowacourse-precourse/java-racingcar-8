package racingcar.simulator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class RandomListTest {
    @Test
    void 랜덤_배열_반환() {
        List<Integer> befoerList = new ArrayList<>();
        befoerList.add(0);
        befoerList.add(0);
        befoerList.add(0);
        List<Integer> moveList = RandomList.getList(befoerList);
        assertEquals(3, moveList.size());
        for (int move : moveList) {
            assertTrue(move == 1 || move == 0);
        }
    }
}
