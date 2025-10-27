package racingcar;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.domain.TryCount;

class TryCountTest extends NsTest {

    @Test
    @DisplayName("시도 횟수 생성 - 성공")
    void racingTryCount_Success() {
        assertSimpleTest(() -> {
            // given
            String input = "5";

            // when
            TryCount tryCount = new TryCount(input);

            // then
            assertThat(tryCount.getCount()).isEqualTo(5);
        });
    }

    @Test
    @DisplayName("시도 횟수 '1' 생성 - 성공 (경계값)")
    void racingTryCount_One_Success() {
        assertSimpleTest(() -> {
            // given
            String input = "1";

            // when
            TryCount tryCount = new TryCount(input);

            // then
            assertThat(tryCount.getCount()).isEqualTo(1);
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"a", "숫자아님", "3.14", " "})
    @DisplayName("시도 횟수가 숫자가 아니면 예외 발생")
    void racingTryCount_NotNumeric_ThrowsException(String nonNumericInput) {
        assertSimpleTest(() -> {
            // when & then
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> new TryCount(nonNumericInput))
                    .withMessage("시도 횟수를 숫자로 입력해주세요.");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-100"})
    @DisplayName("시도 횟수가 1 미만이면 예외 발생")
    void racingTryCount_LessThanOne_ThrowsException(String lessThanOneInput) {
        assertSimpleTest(() -> {
            // when & then
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> new TryCount(lessThanOneInput))
                    .withMessage("1 이상의 시도 횟수를 입력해주세요.");
        });
    }

    @Override
    protected void runMain() {
    }
}