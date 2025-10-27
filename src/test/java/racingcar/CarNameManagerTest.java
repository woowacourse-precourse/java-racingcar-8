package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

public class CarNameManagerTest {
    private void assertIllegalArgument(String input, String expectedMessage) {
        assertThatThrownBy(() -> CarNameManager.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(expectedMessage);
    }

    @Test
    void 문자열_쉼표_기준_분리_테스트() {
        // given
        String input = "pobi,woni,jun";

        // when
        List<String> result = CarNameManager.parse(input);

        // then
        List<String> expected = List.of("pobi", "woni", "jun");
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 입력이_비었으면_예외() {
        assertIllegalArgument(" ", "빈 문자열입니다.");
    }

    @Test
    void 쉼표만_입력되면_예외() {
        assertIllegalArgument(",", "쉼표(,)만 입력되었습니다.");
    }

    @Test
    void 쉼표_사이_공백만_있으면_예외() {
        assertIllegalArgument("pobi,  ,jun", "비어있는 이름이 있습니다.");
    }

    @Test
    void 중복_이름이_있으면_예외(){
        assertIllegalArgument("pobi, jun, woni, pobi", "중복된 이름이 있습니다.");
    }
}
