package racingcar.Utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class InputParserTest {
    InputParser inputParser;

    @BeforeEach
    void setUp() {
        inputParser = new InputParser();
    }

    @Test
    void InputParser_parseCarNamesTest() {
        String input = "Car1,Car2,Car3";

        List<String> carNames = inputParser.parseCarNames(input);

        assertEquals(List.of("Car1", "Car2", "Car3"), carNames);
    }

    @Test
    void InputParser_parseStepCountTest() {
        String input = "5";

        Integer stepCount = inputParser.parseStepCount(input);

        assertEquals(5, stepCount);
    }
}
