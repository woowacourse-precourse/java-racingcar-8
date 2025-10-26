package racingcar.validation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class ValidatorTest {

    @Test
    @DisplayName("성공: 차량 이름 유효성 검증 통과")
    void validateCarNames_success() {
        assertDoesNotThrow(() -> Validator.validateCarNames("pobi,woni,jun"));
        assertDoesNotThrow(() -> Validator.validateCarNames("car1,car2"));
        assertDoesNotThrow(() -> Validator.validateCarNames("car1,car2,car3,car4"));
    }

    @Test
    @DisplayName("실패: 2대 미만의 차량")
    void validateCarNames_fail_minCarNumber() {
        assertThatThrownBy(() -> Validator.validateCarNames("pobi"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("실패: 차량 이름 5글자 초과")
    void validateCarNames_fail_maxNameLength() {
        assertThatThrownBy(() -> Validator.validateCarNames("pobi,LsMin124"))
                .isInstanceOf(IllegalArgumentException.class);

    }

    @Test
    @DisplayName("실패: 공백/null인 차량 이름")
    void validateCarNames_fail_emptyName() {
        assertThatThrownBy(() -> Validator.validateCarNames(null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Validator.validateCarNames(" "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Validator.validateCarNames("pobi,,woni"))
                .isInstanceOf(IllegalArgumentException.class);

    }
}
