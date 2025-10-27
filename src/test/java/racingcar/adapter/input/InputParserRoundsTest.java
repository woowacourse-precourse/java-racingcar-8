package racingcar.adapter.input;

import static org.assertj.core.api.Assertions.*;
import org.junit.jupiter.api.Test;

class InputParserRoundsTest {
    @Test
    void 횟수는_양의_정수만() {
        assertThatThrownBy(() -> InputParser.parseRounds("0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> InputParser.parseRounds("-1"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> InputParser.parseRounds("abc"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(InputParser.parseRounds("5")).isEqualTo(5);
        assertThat(InputParser.parseRounds("  7 ")).isEqualTo(7);
    }
}