package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

// AssertJ의 static import들을 추가합니다.
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

public class ValidatorTest {

    // --- '커밋 2'에서 만들었던 자동차 이름 테스트 ---

    @Test
    @DisplayName("자동차 이름 유효성 검사 (성공)")
    void carNamesValidationSuccess() {
        // "pobi,woni,jun"은 예외를 던지지 않아야 함
        // (void 함수이므로 assertDoesNotThrow를 사용하거나, 그냥 실행)
        Validator.validateCarNames("pobi,woni,jun");
    }

    @ParameterizedTest
    @DisplayName("자동차 이름 유효성 검사 (실패 - 5자 초과)")
    @ValueSource(strings = {"pobi,longname", "abcdef"})
    void carNameTooLong(String input) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> Validator.validateCarNames(input))
                .withMessageContaining("5자 이하");
    }

    @ParameterizedTest
    @DisplayName("자동차 이름 유효성 검사 (실패 - 빈 이름)")
    @ValueSource(strings = {"pobi,,jun", ",pobi", "pobi,"})
    void carNameIsEmpty(String input) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> Validator.validateCarNames(input))
                .withMessageContaining("비어있을 수 없습니다");
    }

    // --- '커밋 5'에서 새로 필요한 시도 횟수 테스트 (함수 이름 수정) ---

    @Test
    @DisplayName("시도 횟수 유효성 검사 (성공)")
    void tryCountValidationSuccess() {
        // "5"는 예외를 던지지 않고 5를 반환해야 함
        assertThat(Validator.parseTryCount("5")).isEqualTo(5);
    }

    @ParameterizedTest
    @DisplayName("시도 횟수 유효성 검사 (실패 - 숫자가 아님)")
    @ValueSource(strings = {"a", " ", "$"})
    void tryCountNotANumber(String input) {
        // 'validateTryCount'가 아니라 'parseTryCount'를 호출해야 함
        assertThatIllegalArgumentException()
                .isThrownBy(() -> Validator.parseTryCount(input)) // "input" -> input 수정
                .withMessageContaining("숫자여야 합니다");
    }

    @ParameterizedTest
    @DisplayName("시도 횟수 유효성 검사 (실패 - 1 미만의 숫자)")
    @ValueSource(strings = {"0", "-1"})
    void tryCountNotPositive(String input) {
        // 'validateTryCount'가 아니라 'parseTryCount'를 호출해야 함
        assertThatIllegalArgumentException()
                .isThrownBy(() -> Validator.parseTryCount(input)) // "input" -> input 수정
                .withMessageContaining("1 이상의 숫자");
    }
}