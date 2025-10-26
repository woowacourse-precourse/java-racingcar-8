package racingcar.application;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class RoundParserTest {

    @Test
    void parse_Success() {
        RoundParser roundParser = new RoundParser();
        String roundNumber = new String("3");

        int result = roundParser.parse(roundNumber);

        assertThat(result).isEqualTo(3);
    }

    @Test
    void parse_NotNumber() {
        RoundParser roundParser = new RoundParser();
        String notNumber = new String("abc");

        assertThatThrownBy(() -> roundParser.parse(notNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자 이외의 값을 입력할 수 없습니다");
    }

    @Test
    void parse_Zero() {
        RoundParser roundParser = new RoundParser();
        String notNegative = new String("0");

        assertThatThrownBy(() -> roundParser.parse(notNegative))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("라운드 수는 양수만 입력 가능합니다");
    }

    @Test
    void parse_NotNegative() {
        RoundParser roundParser = new RoundParser();
        String notNegative = new String("-1");

        assertThatThrownBy(() -> roundParser.parse(notNegative))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("라운드 수는 양수만 입력 가능합니다");
    }

}