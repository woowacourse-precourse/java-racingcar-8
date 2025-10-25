package racingcar.consoleIO;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.enums.Hint;

class ConsoleOutputUtilsTest {

    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        originalOut = System.out;
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @DisplayName("기본 콘솔 출력 성공")
    @Test
    void print() {
        //given
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        //when
        ConsoleOutputUtils.print(Hint.GET_CAR_NAME);

        //then
        assertEquals(Hint.GET_CAR_NAME.text(), outputStream.toString());
    }

    @DisplayName("힌트와 함께 결과 출력 기능 성공")
    @Test
    void printWithHint() {
        //given
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        String raceResult =   "pobi : -\n"
                            + "woni :\n"
                            + "jun : -";

        //when
        ConsoleOutputUtils.printWithHint(Hint.PRINT_EXECUTE_RESULT, raceResult);

        //then
        assertEquals(Hint.PRINT_EXECUTE_RESULT.text() + raceResult, outputStream.toString());
    }
}