package racingcar.parser;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

public class TryCountParserTest {
    @Test
    void 숫자가_아닌_값이_오면_예외가_발생한다() {
        String input = "four";
        Assertions.assertThatThrownBy(() -> TryCountParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 문자열_형식의_숫자가_입력되면_파싱하여_리턴한다() {
        String input = "4";
        int result = TryCountParser.parse(input);
        Assertions.assertThat(result).isEqualTo(4);
    }

    @Test
    void 음수가_입력되면_예외가_발생한다() {
        String input = "-1";
        Assertions.assertThatThrownBy(() -> TryCountParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
