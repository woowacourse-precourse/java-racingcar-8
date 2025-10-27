package racingcar.input;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AttemptCountInputHandlerTest {

    @Test
    @DisplayName("한 자리 숫자 입력을 정수로 변환할 수 있다")
    void parseAttemptCount_SingleDigit() {
        // given
        AttemptCountInputHandler inputHandler = new AttemptCountInputHandler();
        String input = "5";

        // when
        int result = inputHandler.parseAttemptCount(input);

        // then
        assertThat(result).isEqualTo(5);
    }

    @Test
    @DisplayName("여러 자리 숫자 입력을 정수로 변환할 수 있다")
    void parseAttemptCount_MultipleDigits() {
        // given
        AttemptCountInputHandler inputHandler = new AttemptCountInputHandler();
        String input = "100";

        // when
        int result = inputHandler.parseAttemptCount(input);

        // then
        assertThat(result).isEqualTo(100);
    }

    @Test
    @DisplayName("앞뒤 공백이 있는 숫자 문자열을 정수로 변환할 수 있다")
    void parseAttemptCount_WithSpaces() {
        // given
        AttemptCountInputHandler inputHandler = new AttemptCountInputHandler();
        String input = "  10  ";

        // when
        int result = inputHandler.parseAttemptCount(input);

        // then
        assertThat(result).isEqualTo(10);
    }
}
