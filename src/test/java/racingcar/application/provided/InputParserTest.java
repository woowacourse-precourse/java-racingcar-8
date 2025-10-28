package racingcar.application.provided;

import org.junit.jupiter.api.Test;
import racingcar.domain.Race;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatExceptionOfType;
import static org.junit.jupiter.api.Assertions.*;
import static racingcar.config.AppConfig.inputParser;

class InputParserTest {

    @Test
    void parse() {
        InputParser inputParser = inputParser();
        assertThat(inputParser.parse("pobi,woni", "3")).isInstanceOf(Race.class);
    }

    @Test
    void 횟수파싱예외() {
        InputParser inputParser = inputParser();
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> inputParser.parse("pobi,woni", "0"));
    }

    @Test
    void 빈이름파싱예외() {
        InputParser inputParser = inputParser();
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> inputParser.parse("pobi,  ,woni", "3"));
    }

    @Test
    void 이름길이초과파싱예외() {
        InputParser inputParser = inputParser();
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> inputParser.parse("pobi,superlongname", "3"));
    }

}