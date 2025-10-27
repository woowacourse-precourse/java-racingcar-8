package racingcar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

import racingcar.errorCode.Errorcode;
import racingcar.validator.RacingCarInputValidator;

public class RacingCarInputValidatorTest {

    private RacingCarInputValidator racingCarInputValidator;

    @BeforeEach
    void setUp() {
        racingCarInputValidator = new RacingCarInputValidator();
    }

    @Test
    void 시도할_횟수_음수() {
        // given
        String tryCount = "-1";

        //when, then
        assertThrows(IllegalArgumentException.class, () -> racingCarInputValidator.numberValidate(tryCount),
                Errorcode.INVALID_INPUT.getMessage());
    }

    @Test
    void 시도할_횟수_실수() {
        // given
        String tryCount = "1.1";

        //when, then
        assertThrows(IllegalArgumentException.class, () -> racingCarInputValidator.numberValidate(tryCount),
                Errorcode.INVALID_INPUT.getMessage());
    }

    @Test
    void 중복된_자동차_이름() {
        // given
        String carName = "pobi,pobi";

        //when, then
        assertThrows(IllegalArgumentException.class, () -> racingCarInputValidator.nameValidate(carName),
                Errorcode.DUPLICATE_CAR_NAME.getMessage());
    }

    @Test
    void 자동차_이름_길이_5자_이상() {
        // given
        String carName = "pobi,pobipobi";

        //when, then
        assertThrows(IllegalArgumentException.class, () -> racingCarInputValidator.nameValidate(carName),
                Errorcode.INVALID_CAR_NAME_LENGTH.getMessage());
    }

}
