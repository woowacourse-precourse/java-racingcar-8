package racingcar;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class ValidatorTest {

    @DisplayName("자동차 이름으로 빈 문자열이나 null 값을 입력할 경우 예외를 발생시킨다.")
    @ParameterizedTest
    @NullAndEmptySource
    void validate_carNames_emptyOrNull(String input) {
        assertThatThrownBy(() -> Validator.validateCarNames(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("자동차 이름에 알파벳 소문자(a-z)와 쉼표(,) 이외의 문자가 포함되면 예외를 발생시킨다.")
    @ParameterizedTest
    @ValueSource(strings = {"pobi:woni", "pobi;woni", "pobi woni", "pobi1,woni2"})
    void validate_carNames_invalidCharacters(String input) {
        assertThatThrownBy(() -> Validator.validateCarNames(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("자동차 이름의 길이가 5자 초과면 예외를 발생시킨다.")
    @ParameterizedTest
    @ValueSource(strings = {"pobilove", "pobi,woniwo", "pobi,woni,woowawoo"})
    void validate_carNames_nameLength(String input) {
        assertThatThrownBy(() -> Validator.validateCarNames(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("참가하는 자동차가 20대를 초과할 경우 예외를 발생시킨다.")
    @Test
    void validate_carNames_count() {
        String input = "pobi,woni,asd,qwe,zxc,wer,sdf,xcv,ert,dfg,cvb,rty,fgh,vbn,tyu,ghj,bnm,uio,jkl,nm,pok";
        assertThatThrownBy(() -> Validator.validateCarNames(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
