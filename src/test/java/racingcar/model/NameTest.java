package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import racingcar.model.vo.Name;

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

    @Test
    void 이름_생성_시_앞뒤_공백_제거() {
        // given
        String input = " pobi ";

        // when
        Name name = new Name(input);

        // then
        assertThat(name.value()).isEqualTo("pobi");
    }

    @Test
    void 이름_생성_시_값이_null이면_예외처리() {
        // given
        String input = null;

        // expect
        assertThatThrownBy(() -> new Name(input))
            .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름은 1자 이상이어야 해요.");
    }

    @Test
    void 이름_생성_시_값이_공백이면_예외처리() {
        // given
        String input = "";

        // expect
        assertThatThrownBy(() -> new Name(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름은 1자 이상이어야 해요.");
    }

    @Test
    void 이름_생성_시_값이_5자를_초과하면_예외처리() {
        //given
        String input = "pobi12345";

        // expect
        assertThatThrownBy(() -> new Name(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름은 5자 이하여야 해요.");
    }
}
