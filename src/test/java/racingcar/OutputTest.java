package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OutputTest {

    private final PrintStream standardOut = System.out;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outputStreamCaptor));
    }


    @Test
    void resultTest() {

        Output.results(new String[]{"aaa","bbb"},1);

        assertThat(outputStreamCaptor.toString().trim()).doesNotContain("--");
        assertThat(outputStreamCaptor.toString().trim()).contains("aaa :","bbb :","최종 우승자 :","실행 결과");

    }

    @AfterEach
    public void tearDown() {
        System.setOut(standardOut);
    }
}