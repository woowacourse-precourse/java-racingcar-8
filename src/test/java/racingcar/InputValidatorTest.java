package racingcar;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.*;

class InputValidatorTest {
    
    @Test
    void 정상적인_자동차_이름_입력_파싱() {
        List<String> carNames = InputValidator.validateAndParseCarNames("pobi,woni,jun");
        
        assertThat(carNames).containsExactly("pobi", "woni", "jun");
    }
    
    @Test
    void 자동차_이름_입력이_null이면_예외_발생() {
        assertThatThrownBy(() -> InputValidator.validateAndParseCarNames(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("자동차 이름은 비어있을 수 없습니다.");
    }
    
    @Test
    void 자동차_이름_중_5자_초과하면_예외_발생() {
        assertThatThrownBy(() -> InputValidator.validateAndParseCarNames("pobi,abcdef"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("자동차 이름은 5자 이하만 가능합니다.");
    }
    
    @Test
    void 정상적인_시도_횟수_입력() {
        int raceCount = InputValidator.validateRaceCount("5");
        
        assertThat(raceCount).isEqualTo(5);
    }
    
    @Test
    void 시도_횟수가_숫자가_아니면_예외_발생() {
        assertThatThrownBy(() -> InputValidator.validateRaceCount("abc"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("시도 횟수는 숫자여야 합니다.");
    }
    
    @Test
    void 시도_횟수가_0_이하면_예외_발생() {
        assertThatThrownBy(() -> InputValidator.validateRaceCount("0"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("시도 횟수는 양의 정수여야 합니다.");
    }
}