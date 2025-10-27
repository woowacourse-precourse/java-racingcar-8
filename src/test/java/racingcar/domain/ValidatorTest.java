package racingcar.domain;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;
import racingcar.controller.dto.RacingRequest;
import racingcar.service.Validator;


class ValidatorTest {

    @Test
    void 차이름_길이_예외() {
        RacingRequest request = new RacingRequest("10", "aaa,bbb,cccccc");

        assertThatThrownBy(() -> Validator.validateCarNames(request.carNames()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.INVALID_LENGTH_CAR_NAME.getMessage());
    }

    @Test
    void 차이름_공백_예외() {
        RacingRequest request = new RacingRequest("10", "aaa,bbb,,cc");

        assertThatThrownBy(() -> Validator.validateCarNames(request.carNames()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.INVALID_CAR_LIST.getMessage());
    }

    @Test
    void 차이름_콤마엔딩_예외() {
        RacingRequest request = new RacingRequest("10", "aaa,bbb,ccc,,,,");

        assertThatThrownBy(() -> Validator.validateCarNames(request.carNames()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.INVALID_CAR_LIST.getMessage());
    }

    @Test
    void 시행횟수_음수_예외() {
        RacingRequest request = new RacingRequest("-6", "aaa,bbb,ccc");

        assertThatThrownBy(() -> Validator.validateTotalTurn(request.totalTurn()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.INVALID_TOTAL_TURN.getMessage());
    }

    @Test
    void 시행횟수_숫자변환_예외() {
        RacingRequest request = new RacingRequest("안녕", "aaa,bbb,ccccccc");

        assertThatThrownBy(() -> Validator.validateTotalTurn(request.totalTurn()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.NOT_NUMBER_TOTAL_TURN.getMessage());
    }
}