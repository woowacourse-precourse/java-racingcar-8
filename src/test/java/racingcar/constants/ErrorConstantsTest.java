package racingcar.constants;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ErrorConstantsTest {

    @Test
    @DisplayName("에러 메시지 상수들이 올바르게 설정되어 있다")
    void errorConstants() {
        // then
        assertThat(ErrorConstants.EMPTY_CAR_NAME_ERROR.getErrorMessage())
                .isEqualTo("자동차 이름을 입력해주세요.");
        assertThat(ErrorConstants.INVALID_CAR_NAME_ERROR.getErrorMessage())
                .isEqualTo("자동차 이름은 비어있을 수 없습니다.");
        assertThat(ErrorConstants.CAR_NAME_TOO_LONG_ERROR.getErrorMessage())
                .isEqualTo("자동차 이름은 5자 이하여야 합니다.");
        assertThat(ErrorConstants.EMPTY_ATTEMPT_COUNT_ERROR.getErrorMessage())
                .isEqualTo("시도 횟수를 입력해주세요.");
        assertThat(ErrorConstants.INVALID_ATTEMPT_COUNT_ERROR.getErrorMessage())
                .isEqualTo("시도 횟수는 1 이상이어야 합니다.");
        assertThat(ErrorConstants.NON_NUMERIC_ATTEMPT_COUNT_ERROR.getErrorMessage())
                .isEqualTo("시도 횟수는 숫자여야 합니다.");
        assertThat(ErrorConstants.EMPTY_CAR_NAMES_ERROR.getErrorMessage())
                .isEqualTo("자동차 이름이 비어있습니다.");
    }
}
