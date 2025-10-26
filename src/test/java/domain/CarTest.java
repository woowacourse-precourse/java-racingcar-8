package domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarTest {

    @Test
    @DisplayName("자동차 전진 테스트")
    public void 자동차_전진_테스트() throws Exception{
        //given
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        MoveStartegy alwaysTrue = () -> true;
        MoveStartegy alwaysFalse = () -> false;

        //when
        pobi.forward(alwaysTrue);
        woni.forward(alwaysFalse);
        //then
        int pobiLen = pobi.getPosition();
        int woniLen = woni.getPosition();

        assertEquals(pobiLen, 1);
        assertEquals(woniLen, 0);
    }

}