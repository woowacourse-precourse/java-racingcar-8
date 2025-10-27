package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class InputParserTest {

    private final InputParser parser = new InputParser();

    @Test
    void 쉽표로_분리하고_원본을_입력_순으로_반환() {
        String input = "  pobi ,  woni,jun  ";

        List<String> names = parser.parseNames(input);

        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @ParameterizedTest()
    @ValueSource(strings = {
            "",               // 빈 문자열 (split -> [""] → invalid)
            "   ",            // 공백-only
            ",",              // 빈 토큰만 존재
            " , ",            // 트림 후 빈 토큰
            "pobi,",          // 끝에 빈 토큰
            ",pobi",          // 앞에 빈 토큰
            "pobi, ,jun",     // 중간에 빈 토큰
            "abcdef",         // 6자 초과 토큰
            "pobi,abcdef"     // 유효 + 초과 혼합
    })
    void 잘못된_입력은_예외를_던짐(String input) {
        assertThatThrownBy(() -> parser.parseNames(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
