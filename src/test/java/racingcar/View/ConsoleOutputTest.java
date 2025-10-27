package racingcar.View;

import racingcar.Model.CarState;

import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ConsoleOutputTest {
    private PrintStream originalSystemOut;
    private ByteArrayOutputStream actualOutputStream;

    private ConsoleOutput output;

    @BeforeEach
    void setUp() {
        originalSystemOut = System.out;

        actualOutputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(actualOutputStream));

        output = new ConsoleOutput();
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalSystemOut);
        Console.close();
    }

    @Test
    void ConsoleOutput_printText() {
        String expectedInputPrintText = "test";

        output.printText(expectedInputPrintText);

        System.setOut(System.out);
        Assertions.assertEquals(expectedInputPrintText, actualOutputStream.toString());
    }

    @Test
    void ConsoleOutput_printStepResult() {
        String expectedInputPrintText =
            "test : --" + System.lineSeparator()
            + "test2 : ---" + System.lineSeparator()
            + System.lineSeparator();

        CarState carState = new CarState("test", 2);
        CarState carState2 = new CarState("test2", 3);
        List<CarState> carStates = List.of(carState, carState2);

        output.printStepResult(carStates);

        System.setOut(System.out);
        Assertions.assertEquals(expectedInputPrintText, actualOutputStream.toString());
    }

    @Test
    void ConsoleOutput_printGameResult() {
        String expectedInputPrintText = "최종 우승자 : test, test2" + System.lineSeparator();

        List<String> winners = List.of("test", "test2");

        output.printGameResult(winners);

        System.setOut(System.out);
        Assertions.assertEquals(expectedInputPrintText, actualOutputStream.toString());
    }
}
