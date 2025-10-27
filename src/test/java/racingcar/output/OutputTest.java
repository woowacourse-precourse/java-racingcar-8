package racingcar.output;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputTest {
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUpStreams() {
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void 실행_결과_헤더_출력_테스트() {
        Output.printExecutionResultHeader();

        String output = outputStream.toString();
        assertThat(output).contains("실행 결과");
    }

    @Test
    void 라운드_결과_출력_테스트() {
        List<String> results = List.of("pobi : --", "woni : ---", "jun : -");

        Output.printRoundResult(results);

        String output = outputStream.toString();
        assertThat(output).contains("pobi : --");
        assertThat(output).contains("woni : ---");
        assertThat(output).contains("jun : -");
    }

    @Test
    void 단독_우승자_출력_테스트() {
        List<String> winners = List.of("pobi");

        Output.printWinners(winners);

        String output = outputStream.toString();
        assertThat(output).isEqualTo("최종 우승자 : pobi" + System.lineSeparator());
    }

    @Test
    void 공동_우승자_출력_테스트() {
        List<String> winners = List.of("pobi", "jun");

        Output.printWinners(winners);

        String output = outputStream.toString();
        assertThat(output).isEqualTo("최종 우승자 : pobi, jun" + System.lineSeparator());
    }
}
