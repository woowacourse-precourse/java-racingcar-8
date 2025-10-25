package racingcar.controller.command;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class InputTest {

    /**
     * 시도 횟수가 음수인 경우, 시도 횟수가 0인 경우, 자동차 이름이 공백인 경우, 시도 횟수가 공백인 경우, 시도 횟수가 숫자가 아닌 경우
     */
    @ParameterizedTest
    @CsvSource({
            "'pobi,woni', '-1'",
            "'pobi,woni', '0'",
            "'', '5'",
            "'pobi,woni', ''",
            "'pobi,woni', 'a'"
    })
    @DisplayName("유효하지 않은 입력값으로 Input 객체를 생성하면 예외를 발생시킨다.")
    void 유효하지_않은_입력값_예외(String carNames, String tryRound) {
        assertThatThrownBy(() -> new Input(carNames, tryRound))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
