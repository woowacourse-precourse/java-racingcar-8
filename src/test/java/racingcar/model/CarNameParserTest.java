package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CarNameParserTest {
    @DisplayName("[정상 입력] 쉼표 기준으로 문자열 파싱")
    @Test
    void parseWithDelimiter() {
        CarNameParser carNameParser = new CarNameParser();
        String input = "pobi,woni,jun";

        List<String> result = carNameParser.parse(input);

        assertThat(result).hasSize(3);
        assertThat(result.get(0)).isEqualTo("pobi");
        assertThat(result.get(1)).isEqualTo("woni");
        assertThat(result.get(2)).isEqualTo("jun");
    }

    @DisplayName("[예외 입력] 빈 문자열 입력 예외 처리")
    @Test
    void handleEmptyStringInput() {
        CarNameParser carNameParser = new CarNameParser();
        String input = "";

        assertThatThrownBy(() -> carNameParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("빈 문자열");

    }

    @DisplayName("[예외 입력] null 입력 예외 처리")
    @Test
    void handleNullInput() {
        CarNameParser carNameParser = new CarNameParser();

        assertThatThrownBy(() -> carNameParser.parse(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("null");

    }

    @DisplayName("[예외 입력] 구분자가 없는 입력 예외 처리")
    @Test
    void handleInputWithoutDelimiter() {
        CarNameParser carNameParser = new CarNameParser();
        String input = "pobiwonijun";

        assertThatThrownBy(() -> carNameParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("구분자");

    }
}

