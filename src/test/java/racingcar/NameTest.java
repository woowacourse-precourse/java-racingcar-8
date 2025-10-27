package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class NameTest {
    @Test
    void 문자열로_이름_생성() {
        // given
        String input = "pobi";

        // when
        Name name = new Name(input);

        // then
        assertThat(name.value()).isEqualTo(input);
    }
}
