package domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InputValidatorTest {

    @Test
    @DisplayName("이름 입력 검증 테스트")
    public void 이름_검증_테스트() throws Exception{
        //given
        String validName = "pobi";
        String invalidName = " ";

        assertDoesNotThrow(()->InputValidator.validateCarName(validName));
        assertThrows(IllegalArgumentException.class, () -> InputValidator.validateCarName(invalidName));
    }

    @Test
    @DisplayName("라운드 입력 검증 테스트")
    public void 라운드_검증_테스트() throws Exception{
        String validRound = "5";
        String invalidRound = " ";

        assertThrows(IllegalArgumentException.class, () -> InputValidator.validateRoundValue(invalidRound));
        assertDoesNotThrow(()->InputValidator.validateRoundValue(validRound));
    }

}