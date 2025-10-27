package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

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
}
