package racingcar.util;

import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.Test;

class ValidatorTest {
    @Test
    void 자동차_이름_1대_입력시_예외() {
        var carNames = List.of("pobi");

        assertThatThrownBy(() -> Validator.validateCarNames(carNames))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ExceptionMessage.INVALID_QUANTITY_OF_NAMES);
    }

    @Test
    void 자동차_이름_10대_입력시_성공() {
        var carNames = List.of("a1", "a2", "a3", "a4", "a5", "a6", "a7", "a8", "a9", "a10");

        assertThatNoException()
            .isThrownBy(() -> Validator.validateCarNames(carNames));
    }

    @Test
    void 자동차_이름_10대_초과_입력시_예외() {
        var carNames = List.of("a1", "a2", "a3", "a4", "a5", "a6", "a7", "a8", "a9", "a10", "a11");

        assertThatThrownBy(() -> Validator.validateCarNames(carNames))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ExceptionMessage.INVALID_QUANTITY_OF_NAMES);
    }

    @Test
    void 빈_문자열_또는_공백_이름_사용시_예외() {
        var carNames = List.of("pobi", "", "  ");

        assertThatThrownBy(() -> Validator.validateCarNames(carNames))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ExceptionMessage.EMPTY_NAME_NOT_ALLOWED);
    }

    @Test
    void 자동차_이름이_5자_초과하면_예외_발생() {
        var carNames = List.of("pobi", "tjdakf");

        assertThatThrownBy(() -> Validator.validateCarNames(carNames))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ExceptionMessage.NAME_LENGTH_EXCEEDED);
    }

    @Test
    void 영문자_숫자_완성형_한글_이외_입력_시_예외_발생() {
        var carNames = List.of("ㄴJinㄱ", "Lee#3");

        assertThatThrownBy(() -> Validator.validateCarNames(carNames))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ExceptionMessage.INVALID_NAME_FORMAT);
    }

    @Test
    void 중복된_이름_입력_시_예외() {
        var carNames = List.of("pobi", "cary", "pobi");

        assertThatThrownBy(() -> Validator.validateCarNames(carNames))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ExceptionMessage.OVERLAP_NAME_NOT_ALLOWED);
    }

    @Test
    void 올바른_자동차_이름_입력_테스트() {
        var carNames = List.of("pobi", "woni", "cary1", "cary2");

        assertThatNoException()
            .isThrownBy(() -> Validator.validateCarNames(carNames));
    }

    @Test
    void 시도할_횟수는_1부터_10사이의_자연수만_허용() {
        String[] input = {"11", "", "0", "삼", " 09"};
        for (String attemptCount : input) {
            assertThatThrownBy(() -> Validator.validateAttemptCount(attemptCount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.INVALID_NUMBER_OF_ATTEMPTS);
        }
    }
}