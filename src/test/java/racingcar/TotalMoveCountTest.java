package racingcar;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class TotalMoveCountTest {

    @DisplayName("유효한 이동 횟수 생성 성공")
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 10, Integer.MAX_VALUE})
    void of(int value) {
        //when
        TotalMoveCount totalMoveCount = TotalMoveCount.of(value);

        //then
        assertEquals(value, totalMoveCount.getInt());
    }

    @DisplayName("1보다 작은 총 이동 횟수 예외 발생")
    @ParameterizedTest
    @ValueSource(ints = {-1, 0})
    void of_should_fail(int value) {
        //when
        Executable executable = () -> TotalMoveCount.of(value);

        //then
        assertThrows(IllegalArgumentException.class, executable);
    }
}