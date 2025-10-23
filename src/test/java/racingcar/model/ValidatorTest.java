package racingcar.model;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;


class ValidatorTest {

    RacingRequest request = new RacingRequest("-6", "aaa,bbb,ccccccc,,,");

    @Test
    void 차이름_길이_예외() {

        assertThatThrownBy(() -> Validator.validateCarNames(request))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.INVALID_LENGTH_CAR_NAME.getMessage());
    }

    @Test
    void 시행횟수_음수_예외() {

        assertThatThrownBy(() -> Validator.validateTotalTurn(request))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.INVALID_TOTAL_TURN.getMessage());
    }

    @Test
    void 시행횟수_숫자변환_예외() {
        RacingRequest request = new RacingRequest("안녕", "aaa,bbb,ccccccc");

        assertThatThrownBy(() -> Validator.validateTotalTurn(request))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.NOT_NUMBER_TOTAL_TURN.getMessage());
    }
}