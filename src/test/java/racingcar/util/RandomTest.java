package racingcar.util;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RandomTest {
    public class OutputManager{

    }

    @BeforeEach
    void setUp() {

    }

    @Test
    void testFunctionA_Success() {
        // Given
        String input = "test input";
        String expectedResult = "TEST INPUT";

        // When
        String actualResult = "";

        // Then
        assertThat(actualResult)
                .isNotNull() // null이 아닌지 확인
                .isEqualTo(expectedResult); // 기대값과 실제값이 같은지 확인
    }
}
