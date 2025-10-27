package racingcar.dto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class RoundRequestTest {
    @Test
    void 정상_입력시_객체_생성() {
        // given
        String input = "5";

        // when
        RoundRequest request = RoundRequest.of(input);

        // then
        assertThat(request.round()).isEqualTo(5);
    }

    @Test
    void 빈_문자열_입력시_예외_발생() {
        // given
        String input = "";

        // expected
        assertThatThrownBy(() -> RoundRequest.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("값을 입력해주세요.");
    }

    @Test
    void 공백만_입력시_예외_발생() {
        // given
        String input = "   ";

        // expected
        assertThatThrownBy(() -> RoundRequest.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("값을 입력해주세요.");
    }

    @Test
    void 숫자가_아닌_문자열_입력시_예외_발생() {
        // given
        String input = "abc";

        // expected
        assertThatThrownBy(() -> RoundRequest.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자를 입력해주세요.");
    }

    @Test
    void 소수점_입력시_예외_발생() {
        // given
        String input = "5.5";

        // expected
        assertThatThrownBy(() -> RoundRequest.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자를 입력해주세요.");
    }

    @Test
    void 음수_입력시_객체_생성() {
        // given
        String input = "-1";

        // when
        RoundRequest request = RoundRequest.of(input);

        // then
        assertThat(request.round()).isEqualTo(-1);
    }
}