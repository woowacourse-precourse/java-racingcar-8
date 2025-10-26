package racingcar.constants;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MessageConstantsTest {

    @Test
    @DisplayName("메시지 상수들이 올바르게 설정되어 있다")
    void messageConstants() {
        // then
        assertThat(MessageConstants.CAR_NAME_INPUT_MESSAGE.getMessage())
                .isEqualTo("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        assertThat(MessageConstants.ATTEMPT_COUNT_INPUT_MESSAGE.getMessage())
                .isEqualTo("시도할 횟수는 몇 회인가요?");
        assertThat(MessageConstants.EXECUTION_RESULT_MESSAGE.getMessage())
                .isEqualTo("\n실행 결과");
        assertThat(MessageConstants.FINAL_WINNER_MESSAGE.getMessage())
                .isEqualTo("최종 우승자 : ");
    }
}
