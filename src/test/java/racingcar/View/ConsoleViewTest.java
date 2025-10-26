package racingcar.View;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ConsoleViewTest {
    private PrintStream originalSystemOut;
    private ByteArrayOutputStream actualOutputStream;

    private ConsoleInput input;
    private ConsoleOutput output;
    private ConsoleView view;

    @BeforeEach
    void setUp() {
        originalSystemOut = System.out;

        actualOutputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(actualOutputStream));

        input = new ConsoleInput();
        output = new ConsoleOutput();
        view = new ConsoleView(input, output);
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalSystemOut);
        Console.close();
    }

    @Test
    void ConsoleView_printAndGetInputTest() {
        String testInputPrintText = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
        String expectedInputPrintText = testInputPrintText + System.lineSeparator();
        String testUserInputText = "pobi,woni,jun";

        System.setIn(new ByteArrayInputStream(testUserInputText.getBytes()));

        String actualUserInput = view.printAndGetInput(testInputPrintText);

        System.setOut(System.out);
        Assertions.assertEquals(expectedInputPrintText, actualOutputStream.toString());
        Assertions.assertEquals(testUserInputText, actualUserInput);
    }
}
