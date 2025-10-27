package racingcar.util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ListUtilTest {

    @Test
    void 빈_문자열을_제거한다() {
        List<String> result = ListUtil.filterEmptyElements(List.of("pobi", "", "woni"));
        
        assertThat(result).containsExactly("pobi", "woni");
    }

    @Test
    void 요소의_앞뒤_공백을_제거한다() {
        List<String> result = ListUtil.trimElements(List.of(" pobi", "woni ", "  jun "));

        assertThat(result).containsExactly("pobi", "woni", "jun");
    }
}
