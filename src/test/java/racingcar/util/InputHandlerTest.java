package racingcar.util;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.util.InputHandler;
import racingcar.validator.AttemptValidator;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("InputHandler 테스트")
class InputHandlerTest {

    @Test
    @DisplayName("정상적인 자동차 이름 파싱 테스트")
    void parseCarNames_정상입력() {
        
        String input = "pobi,woni,jun";
        
        
        List<String> result = InputHandler.parseCarNames(input);
        
        
        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @ParameterizedTest
    @ValueSource(strings = {"pobiiii", "woniiii", "juniiii"})
    @DisplayName("5자 초과 자동차 이름 파싱 시 예외 발생")
    void parseCarNames_5자초과(String input) {
        
        assertThatThrownBy(() -> InputHandler.parseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하여야 합니다.");
    }


    @Test
    @DisplayName("빈 자동차 이름 파싱 시 예외 발생")
    void parseCarNames_빈이름() {
        
        String input = "pobi,,jun";
        
        
        assertThatThrownBy(() -> InputHandler.parseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 빈 값일 수 없습니다.");
    }

    @Test
    @DisplayName("정상적인 시도 횟수 검증 테스트")
    void attemptValidator_정상입력() {
        
        String input = "1";
        
        int result = AttemptValidator.validateAndParse(input);
        
        assertThat(result).isEqualTo(1);
    }
    @ParameterizedTest
    @ValueSource(strings = {"x", "c", "abc"})
    @DisplayName("숫자가 아닌 값 입력 시 예외 발생")
    void getAttempts_숫자아님(String input) {
        
        assertThatThrownBy(() -> AttemptValidator.validateAndParse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("숫자가 아닌 값이 입력되었습니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-5"})
    @DisplayName("음수 또는 0인 시도 횟수 입력 시 예외 발생")
    void attemptValidator_음수또는0(String input) {
        
        assertThatThrownBy(() -> AttemptValidator.validateAndParse(input))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("시도 횟수는 1 이상이어야 합니다.");
    }

} 
