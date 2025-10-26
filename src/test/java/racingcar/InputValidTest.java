package racingcar;

import org.junit.jupiter.api.Test;
import racingcar.controller.RacingCarController;

import static org.junit.jupiter.api.Assertions.*;

class InputValidTest {

    RacingCarController controller = new RacingCarController();

    @Test
    void 이름검증_정상입력(){
        String[] result = controller.checkNameValid("pobi, woni, jun");
        assertArrayEquals(new String[]{"pobi", "woni", "jun"}, result);
    }

    @Test
    void 이름검증_빈입력(){
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> controller.checkNameValid(""));
        assertEquals("입력값이 존재하지 않습니다", e.getMessage());
    }

    @Test
    void 이름검증_5글자초과(){
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> controller.checkNameValid("pobipobi, woni, jun"));
        assertEquals("이름이 5자 이하가 아닙니다", e.getMessage());
    }

    @Test
    void 시도횟수_정상입력(){
        assertDoesNotThrow(() -> controller.checkTryNumValid("5"));
    }

    @Test
    void 시도횟수_빈입력(){
        assertThrows(IllegalArgumentException.class, () -> controller.checkTryNumValid(""));
    }

    @Test
    void 시도횟수_숫자아님(){
        assertThrows(IllegalArgumentException.class, () -> controller.checkTryNumValid("@#$"));
    }
}