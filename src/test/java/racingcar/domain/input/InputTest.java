package racingcar.domain.input;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class InputTest {
    
    @Test
    @DisplayName("빈 문자열 Input 생성 실패")
    void createInputWithBlank() {
        assertThrows(IllegalArgumentException.class, () -> new Input(""));
    }

    @Test
    @DisplayName("공백 문자열 Input 생성 실패")
    void createInputWithSpace() {
        assertThrows(IllegalArgumentException.class, () -> new Input("   "));
    }
}