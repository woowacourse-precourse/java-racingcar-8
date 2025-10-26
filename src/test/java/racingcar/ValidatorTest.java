package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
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

    @DisplayName("제대로 된 자동차 이름 입력이 들어오면 검증 후 List<String>을 반환한다.")
    @Test
    void validate_carNames_success() {
        String validNames = "pobi,woni,jun";
        List<String> carEntry = List.of("pobi", "woni", "jun");

        assertThat(Validator.validateCarNames(validNames)).isEqualTo(carEntry);
    }

    @DisplayName("시도 횟수로 빈 문자열이나 null 값을 입력할 경우 예외를 발생시킨다.")
    @ParameterizedTest
    @NullAndEmptySource
    void validate_attemptCount_emptyOrNull(String input) {
        assertThatThrownBy(() -> Validator.validateAttemptCount(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("시도 횟수로 숫자가 아닌 값을 입력할 경우 예외를 발생시킨다.")
    @ParameterizedTest
    @ValueSource(strings = {" ", "1,", "?", "1,4"})
    void validate_attemptCount_invalidCharacter(String input) {
        assertThatThrownBy(() -> Validator.validateAttemptCount(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("시도 횟수로 1회 미만, 100을 초과일 경우 예외를 발생시킨다.")
    @ParameterizedTest
    @ValueSource(strings = {"0", "101", "123123123"})
    void validate_attemptCount_Max(String input) {
        assertThatThrownBy(() -> Validator.validateAttemptCount(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("제대로 된 시도 횟수를 입력하면 검증 후 int를 반환한다.")
    @Test
    void validate_attemptCount_success() {
        String AttemptCount = "10";
        int count = 10;
        assertThat(Validator.validateAttemptCount(AttemptCount)).isEqualTo(count);
    }
}
