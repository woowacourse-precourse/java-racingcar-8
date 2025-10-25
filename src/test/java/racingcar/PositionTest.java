package racingcar;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PositionTest {

    @DisplayName("이동 성공")
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, Integer.MAX_VALUE - 1})
    void goForward(int moveCount) {
        //given
        Position position = new Position();

        //when
        for(int i = 0; i < moveCount; i++) {
            position.goForward();
        }

        //then
        assertEquals(moveCount, position.getInt());
    }

    @DisplayName("최대 위치 도달시 이동하지 않음")
    @Test
    void goForward2() {
        //given
        Position position = new Position();

        //when
        for(int i = 0; i < Integer.MAX_VALUE; i++) {
            position.goForward();
        }

        //then
        assertEquals(Integer.MAX_VALUE, position.getInt());
    }
    
}