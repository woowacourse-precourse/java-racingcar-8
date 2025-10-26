package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.service.CountInputValidator;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class CountInputTest {

    @Test
    @DisplayName("입력값 숫자 검증 테스트")
    void countTest() {
        assertThatThrownBy(() -> CountInputValidator.countInputValidator("ab"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자만 입력 가능합니다.");
    }

    @Test
    @DisplayName("입력값 공백 처리 기능 테스트")
    void countBlankTest() {
        assertThat(CountInputValidator.countInputValidator("  10 ")).isEqualTo("10");
    }

    @Test
    @DisplayName("정상 입력값 테스트")
    void successTest() {
        assertThat(CountInputValidator.countInputValidator("10")).isEqualTo("10");
    }
}
