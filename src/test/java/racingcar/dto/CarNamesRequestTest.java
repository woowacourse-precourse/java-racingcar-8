package racingcar.dto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CarNamesRequestTest {
    @Test
    void 정상_입력시_객체_생성() {
        // given
        String input = "pobi,woni,jun";

        // when
        CarNamesRequest request = CarNamesRequest.of(input);

        // then
        assertThat(request.carNames()).containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 빈_문자열_입력시_예외_발생() {
        // given
        String input = "";

        // when & then
        assertThatThrownBy(() -> CarNamesRequest.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("값을 입력해주세요.");
    }

    @Test
    void 공백만_입력시_예외_발생() {
        // given
        String input = "   ";

        // when & then
        assertThatThrownBy(() -> CarNamesRequest.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("값을 입력해주세요.");
    }

    @Test
    void 공백_포함_입력시_trim_처리() {
        // given
        String input = " pobi , woni , jun ";

        // when
        CarNamesRequest request = CarNamesRequest.of(input);

        // then
        assertThat(request.carNames()).containsExactly("pobi", "woni", "jun");
    }
}
