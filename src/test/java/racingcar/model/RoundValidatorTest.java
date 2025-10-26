package racingcar.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import racingcar.validator.RoundValidator;

class RoundValidatorTest {

    @Test
    void 올바른_횟수(){
        assertDoesNotThrow(()->RoundValidator.validate(5));
    }

    @Test
    void 횟수가_1보다_작은_경우() {
        assertThrows(IllegalArgumentException.class, () ->
                RoundValidator.validate(-1)
        );
    }
}