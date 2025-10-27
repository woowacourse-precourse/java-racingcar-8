package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.constant.ErrorMessage.INVALID_ROUND_COUNT_FORMAT;
import static racingcar.constant.ErrorMessage.INVALID_ROUND_COUNT_RANGE;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("시도 횟수 테스트")
public class RoundCountTest {

    @ParameterizedTest
    @ValueSource(strings = {"하나", "둘", "abc", "5.5"})
    void 시도_횟수가_정수가_아니면_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> RoundCount.from(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_ROUND_COUNT_FORMAT.getMessage());
    }


    @ParameterizedTest
    @ValueSource(strings = {" -2 ", "-1", "-125    ", "0  "})
    void 시도_횟수가_0_이하인_경우_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> RoundCount.from(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_ROUND_COUNT_RANGE.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"   1", " 4", "10    ", "  4  "})
    void 시도_횟수가_자연수인_경우_예외가_발생하지_않는다(String input) {
        // act & assert
        assertThatCode(() -> RoundCount.from(input))
                .doesNotThrowAnyException();
    }

    @Test
    void 라운드_수만큼_action을_실행한다() {
        // arrange
        RoundCount roundCount = RoundCount.from("3");
        int[] count = {0};

        // act
        roundCount.forEachRound(i -> count[0]++);

        // assert
        assertThat(count[0]).isEqualTo(3);
    }
}
