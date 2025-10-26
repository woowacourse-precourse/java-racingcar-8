package racingcar.util;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StringParserTest {

    @Test
    @DisplayName("문자열 parser 기능 테스트")
    void parseCarNamesTest() {
        String carNames = "KIM, HEUNG, SEOK";
        List<String> nameCollections = StringParser.parseCarNames(carNames);
        Assertions.assertThat(nameCollections).containsExactly("KIM", "HEUNG", "SEOK");
    }
}