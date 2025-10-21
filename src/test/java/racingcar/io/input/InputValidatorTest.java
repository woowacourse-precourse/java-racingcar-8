package racingcar.io.input;

import static org.junit.jupiter.api.Assertions.*;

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
}