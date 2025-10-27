package racingcar.service.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConverterTest {
    @Test
    @DisplayName("문자열을 정수로 변환한다")
    void convert() {
        // given
        String input = "5";

        // when
        int tryCount = Converter.toInt(input);

        // then
        assertEquals(tryCount, 5);
    }
}