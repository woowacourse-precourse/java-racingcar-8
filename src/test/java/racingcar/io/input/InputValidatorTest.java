package racingcar.io.input;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputValidatorTest {

    @Test
    @DisplayName("빈 이름 리스트를 입력한 경우 예외가 발생한다.")
    void should_throw_exception_for_empty_name_list() {
        List<String> input = List.of();
        assertThrows(IllegalArgumentException.class, () -> {
            InputValidator.validateNames(input);
        });
    }

    @Test
    @DisplayName("이름이 빈 문자열인 경우 예외가 발생한다.")
    void should_throw_exception_for_empty_name() {
        List<String> input = List.of("car1", "   ", "car3");
        assertThrows(IllegalArgumentException.class, () -> {
            InputValidator.validateNames(input);
        });
    }

    @Test
    @DisplayName("이름이 5자를 초과하는 경우 예외가 발생한다.")
    void should_throw_exception_for_long_name() {
        List<String> input = List.of("car1", "longname", "car3");
        assertThrows(IllegalArgumentException.class, () -> {
            InputValidator.validateNames(input);
        });
    }

    @Test
    @DisplayName("시도 횟수에 숫자로 구성된 문자열을 입력한 경우 해당 숫자를 반환한다.")
    void should_validate_numeric_attempts() {
        String input = "5";
        int result = InputValidator.validateTries(input);
        assertEquals(5, result);
    }

    @Test
    @DisplayName("시도 횟수에 null을 입력한 경우 예외가 발생한다.")
    void should_throw_exception_for_null_attempts() {
        String input = null;
        assertThrows(IllegalArgumentException.class, () -> {
            InputValidator.validateTries(input);
        });
    }

    @Test
    @DisplayName("시도 횟수에 빈 문자열을 입력한 경우 예외가 발생한다.")
    void should_throw_exception_for_empty_attempts() {
        String input = "   ";
        assertThrows(IllegalArgumentException.class, () -> {
            InputValidator.validateTries(input);
        });
    }


    @Test
    @DisplayName("시도 횟수에 숫자가 아닌 문자열을 입력한 경우 예외가 발생한다.")
    void should_throw_exception_for_non_numeric_attempts() {
        String input = "five";
        assertThrows(IllegalArgumentException.class, () -> {
            InputValidator.validateTries(input);
        });
    }
}
