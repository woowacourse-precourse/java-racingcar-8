package domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarTest {

    @Test
    @DisplayName("자동차 전진 테스트")
    public void 자동차_전진_테스트() throws Exception{
        //given
        MoveStartegy alwaysTrue = () -> true;
        MoveStartegy alwaysFalse = () -> false;

        Car pobi = new Car("pobi",alwaysTrue);
        Car woni = new Car("woni", alwaysFalse);
        //when
        pobi.forward();
        woni.forward();
        //then
        int pobiLen = pobi.getPosition();
        int woniLen = woni.getPosition();

        assertEquals(pobiLen, 1);
        assertEquals(woniLen, 0);
    }

}