package racingcar.Controller;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.Model.RandomNumberGenerator;
import racingcar.Utils.InputParser;
import racingcar.Utils.InputValidator;
import racingcar.View.ConsoleInput;
import racingcar.View.ConsoleOutput;
import racingcar.View.ConsoleView;

public class RacingCarControllerTest {
    private PrintStream originalSystemOut;
    private ByteArrayOutputStream actualOutputStream;

    private final ConsoleView view = new ConsoleView(
        new ConsoleInput(),
        new ConsoleOutput()
    );

    private RacingCarController controller;

    @BeforeEach
    void setUp() {
        originalSystemOut = System.out;

        actualOutputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(actualOutputStream));

        controller = new RacingCarController(
            new InputParser(),
            new InputValidator(),
            new RandomNumberGenerator(),
            new ConsoleView(
                new ConsoleInput(),
                new ConsoleOutput()
            )
        );
    }

    @AfterEach
    void tearDown() {
        view.closeConsole();
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "car1,car2,car3\n1",
        "car1,car2,car3\n01000",
        "car1\n5"
    })
    void RacingCarController_Run_PassTest(String testUserInputText) {
        System.setIn(new ByteArrayInputStream(testUserInputText.getBytes()));

        assertDoesNotThrow(controller::run);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "\n3",
            "car123,car2,car3\n5",
            "car1,,car3\n5",
            "car1,car2,car3\n0",
            "car1,car2,car3\n-1",
            "car1,car2,car3\na"
    })
    void RacingCarController_Run_ErrorTest(String testUserInputText) {
        System.setIn(new ByteArrayInputStream(testUserInputText.getBytes()));

        assertThrows(IllegalArgumentException.class,controller::run);
    }
}
