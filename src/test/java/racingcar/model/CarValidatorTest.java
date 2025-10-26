package racingcar.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.validator.CarValidator;

class CarValidatorTest {

    @Test
    void 올바른_대수() {
        assertDoesNotThrow(() -> CarValidator.validateNumber(List.of("pobi", "woni", "jun")));
    }

    @Test
    void 자동차가_2대_이하면_오류() {
        assertThrows(IllegalArgumentException.class, () ->
                CarValidator.validateNumber(List.of("pobi"))
        );
    }

    @Test
    void 올바른_이름(){
        assertDoesNotThrow(() -> CarValidator.validateName("pobi"));
    }

    @Test
    void 자동차_이름이_빈_값이면_오류() {
        assertThrows(IllegalArgumentException.class, () ->
                CarValidator.validateName("")
        );
    }

    @Test
    void 자동차_이름이_5자_초과면_오류() {
        assertThrows(IllegalArgumentException.class, () ->
                CarValidator.validateName("avante")
        );
    }
}