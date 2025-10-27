package racingcar.consoleIO;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.enums.Hint;

class ConsoleInputUtilsTest {

    private InputStream originalIn;

    @BeforeEach
    void setUp() {
        originalIn = System.in;
    }

    @AfterEach
    void tearDown() {
        Console.close();
        System.setIn(originalIn);
    }

    @DisplayName("기본 콘솔 입력 기능 성공")
    @Test
    void readInputWithHint() {
        //given
        System.setIn(new ByteArrayInputStream("pobi,woni, 1".getBytes()));

        //when
        String input = ConsoleInputUtils.readInputWithHint(Hint.GET_CAR_NAME);

        //then
        assertEquals("pobi,woni, 1", input);
    }

    @DisplayName("콘솔 입력이 공백인 경우 예외")
    @Test
    void readInputWithHint2() {
        //given
        System.setIn(new ByteArrayInputStream("".getBytes()));

        //when
        Executable executable = () -> ConsoleInputUtils.readInputWithHint(Hint.GET_CAR_NAME);

        //then
        assertThrows(IllegalArgumentException.class, executable);
    }
}