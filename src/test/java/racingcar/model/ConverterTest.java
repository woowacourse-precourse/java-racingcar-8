package racingcar.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ConverterTest {

    @Test
    void 정상_변환() {
        assertEquals(5, Converter.convertToInt("5"));
    }

    @Test
    void 숫자가_아닌_값_오류(){
        assertThrows(IllegalArgumentException.class, () -> Converter.convertToInt("pobi"));
    }
}