package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.support.Validators;
import racingcar.support.error.ErrorCode;


import java.util.List;

import static org.assertj.core.api.Assertions.*;

@DisplayName("이름 검증")
public class ValidatorsNameTest {

    @Test
    @DisplayName("정상 입력이면 입력 순서대로 파싱한다")
    void parsesValidNameListInOrder() {
        List<String> names = Validators.parseAndValidateNames("pobi,woni,jun");
        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("빈 토큰 포함되면 예외")
    void throwsOnBlankToken() {
        assertThatThrownBy(() -> Validators.parseAndValidateNames("pobi,,jun"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_NAME_RULE.message());
    }

    @Test
    @DisplayName("공백이 입력되면 예외")
    void throwsOnBlankOrEmptyToken() {
        assertThatThrownBy(() -> Validators.parseAndValidateNames(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_NAME_RULE.message());
    }

    @Test
    @DisplayName("이름 길이가 1~5자가 아니면 예외")
    void throwsOnNameLengthOutOfRange() {
        assertThatThrownBy(() -> Validators.parseAndValidateNames("abcdef"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_NAME_RULE.message());
    }

    @Test
    @DisplayName("중복 이름이 존재하면 예외")
    void throwsOnDuplicateNames() {
        assertThatThrownBy(() -> Validators.parseAndValidateNames("pobi,pobi,jun"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.DUPLICATE_NAME.message());
    }

    @Test
    @DisplayName("입력이 null이면 예외")
    void throwsOnNullInput() {
        assertThatThrownBy(() -> Validators.parseAndValidateNames(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.NULL_INPUT.message());
    }

}
