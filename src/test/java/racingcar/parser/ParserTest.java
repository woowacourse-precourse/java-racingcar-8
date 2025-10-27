package racingcar.parser;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ParserTest {
    @Test
    void roundCountMustBeInteger() {
        assertThrows(IllegalArgumentException.class, () -> Parser.parsedRoundCountRequest("abc"));
    }

    @Test
    void roundCountMustBePositive() {
        assertThrows(IllegalArgumentException.class, () -> Parser.parsedRoundCountRequest("0"));
        assertThrows(IllegalArgumentException.class, () -> Parser.parsedRoundCountRequest("-3"));
    }

    @Test
    void validRoundCountParsesCorrectly() {
        int count = Parser.parsedRoundCountRequest("5");
        assertEquals(5, count);
    }
}