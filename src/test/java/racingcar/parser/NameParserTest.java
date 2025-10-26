package racingcar.parser;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NameParserTest {

    @Test
    @DisplayName("유효한 이름 목록 입력 시 정상적으로 파싱 및 리스트 생성")
    void parseNameSuccess() {
        String validNamesInput = "pobi,woni,jun";

        List<String> result = NameParser.parseName(validNamesInput);

        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals(List.of("pobi", "woni", "jun"), result);
    }

    @Test
    @DisplayName("공백 및 불필요한 쉼표를 제거하고 이름 목록 파싱")
    void parseNameWithExtraWhitespaceAndDelimiter() {
        String inputWithSpaces = " a, b, c, ";

        List<String> result = NameParser.parseName(inputWithSpaces);

        assertEquals(3, result.size());
        assertEquals(List.of("a", "b", "c"), result);
    }

    @Test
    @DisplayName("null 입력 시 IllegalArgumentException 발생")
    void testThrowExceptionWhenInputIsNullOrEmpty() {
        String invalidInput = null;

        assertThrows(IllegalArgumentException.class, () -> NameParser.parseName(invalidInput));
    }

    @Test
    @DisplayName("공백 문자열(Blank) 입력 시 IllegalArgumentException 발생")
    void testThrowExceptionWhenInputIsBlank() {
        String invalidInput = " ";

        assertThrows(IllegalArgumentException.class, () -> NameParser.parseName(invalidInput));
    }

    @Test
    @DisplayName("중복된 이름이 포함될 경우 IllegalArgumentException 발생")
    void throwExceptionWhenDuplicateNamesExist() {
        String duplicateNames = "pobi,woni,pobi";

        assertThrows(IllegalArgumentException.class, () -> NameParser.parseName(duplicateNames));
    }

}