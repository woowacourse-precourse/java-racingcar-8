package racingcar.io;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ConsoleOutputTest {
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream out;

    @BeforeEach
    void setUp() {
        out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void 출력_테스트() {
        Output view = new ConsoleOutput();
        String prompt = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";

        view.println(prompt);

        String stdout = out.toString(StandardCharsets.UTF_8);
        assertTrue(stdout.contains(prompt));
    }
}
