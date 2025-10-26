package racingcar.application;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class CarNameParserTest {

    private final CarNameParser carNameParser = new CarNameParser();

    @Test
    void parse_ExternalWhitespace() {
        String userRawInput = new String("Pobi, woni,       jun");

        List<String> parsed = carNameParser.parse(userRawInput);

        assertThat(parsed).isEqualTo(List.of("Pobi", "woni", "jun"));
    }

    @Test
    void parse_InternalWhitespace() {
        String userRawInput = new String("Po    bi      , woni,       jun");

        List<String> parsed = carNameParser.parse(userRawInput);

        assertThat(parsed).isEqualTo(List.of("Po    bi", "woni", "jun"));
    }
}