package racingcar.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringToIntegerParserTest {

    @Test
    @DisplayName("숫자가 아닌값을 parsing하려 할때 IllegalArgumentException을 던진다")
    void numberFormatErrorTest() {
        // given
        String input = "a";
        // when // then
        assertThatThrownBy(() -> StringToIntegerParser.parseInt(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}