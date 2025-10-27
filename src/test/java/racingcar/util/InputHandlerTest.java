package racingcar.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class InputHandlerTest {
    @Test
    @DisplayName("쉼표로 구분된 문자열을 올바르게 분리한다")
    void split_success() {
        List<String> result = InputHandler.splitByComma("pobi, woni, jun");
        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("null 입력 시 예외 발생")
    void split_nullInput_throwsException() {
        assertThatThrownBy(() -> InputHandler.splitByComma(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("공백 포함 입력을 trim하여 분리한다")
    void split_trimmedValues() {
        List<String> result = InputHandler.splitByComma("  pobi , woni  ");
        assertThat(result).containsExactly("pobi", "woni");
    }

    @Test
    @DisplayName("올바른 이름 리스트는 예외가 발생하지 않는다")
    void validate_validNames() {
        List<String> names = List.of("pobi", "woni", "jun");
        assertThatCode(() -> InputHandler.validateNames(names))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("빈 리스트는 예외 발생")
    void validate_emptyList_throwsException() {
        List<String> names = List.of();
        assertThatThrownBy(() -> InputHandler.validateNames(names))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("빈 문자열 이름이 포함되면 예외 발생")
    void validate_blankName_throwsException() {
        List<String> names = List.of("pobi", "");
        assertThatThrownBy(() -> InputHandler.validateNames(names))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("이름이 5자 초과면 예외 발생")
    void validate_longName_throwsException() {
        List<String> names = List.of("pobi", "longname");
        assertThatThrownBy(() -> InputHandler.validateNames(names))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("양의 정수 입력 시 정상적으로 파싱된다")
    void parse_validPositiveInt() {
        int result = InputHandler.parsePositiveInt("5");
        assertThat(result).isEqualTo(5);
    }

    @Test
    @DisplayName("문자열에 공백이 있어도 정상적으로 파싱된다")
    void parse_trimmedInput() {
        int result = InputHandler.parsePositiveInt("   10  ");
        assertThat(result).isEqualTo(10);
    }

    @Test
    @DisplayName("0 이하 입력 시 예외 발생")
    void parse_zeroOrNegative_throwsException() {
        assertThatThrownBy(() -> InputHandler.parsePositiveInt("0"))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> InputHandler.parsePositiveInt("-3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("숫자가 아닌 문자열 입력 시 예외 발생")
    void parse_notNumber_throwsException() {
        assertThatThrownBy(() -> InputHandler.parsePositiveInt("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("null 입력 시 예외 발생")
    void parse_nullInput_throwsException() {
        assertThatThrownBy(() -> InputHandler.parsePositiveInt(null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}

