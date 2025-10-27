package racingcar.view;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("OutputView")
class OutputViewTest {

    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(System.out);
    }

    @Nested
    @DisplayName("printExecutionResult method")
    class PrintExecutionResultMethodTest {

        @Test
        @DisplayName("Prints execution result message")
        void printExecutionResult_shouldPrintExecutionResultMessage() {
            OutputView.printExecutionResult();

            assertThat(outputStream.toString().trim())
                .isEqualTo("실행 결과");
        }
    }

    @Nested
    @DisplayName("printRaceResult method")
    class PrintRaceResultMethodTest {

        @Test
        @DisplayName("Prints formatted race result for multiple cars")
        void printRaceResult_shouldPrintFormattedRaceResult() {
            List<String> carNames = Arrays.asList("pobi", "woni", "jun");
            List<Integer> positions = Arrays.asList(1, 2, 0);

            OutputView.printRaceResult(carNames, positions);

            String expectedOutput = String.join(System.lineSeparator(),
                "pobi : -",
                "woni : --",
                "jun : ",
                ""
            ) + System.lineSeparator();
            assertThat(outputStream.toString()).isEqualTo(expectedOutput);
        }

        @Test
        @DisplayName("Handles cars with zero position")
        void printRaceResult_shouldHandleCarsWithZeroPosition() {
            List<String> carNames = Arrays.asList("pobi", "woni");
            List<Integer> positions = Arrays.asList(0, 0);

            OutputView.printRaceResult(carNames, positions);

            String expectedOutput = String.join(System.lineSeparator(),
                "pobi : ",
                "woni : ",
                ""
            ) + System.lineSeparator();
            assertThat(outputStream.toString()).isEqualTo(expectedOutput);
        }
    }

    @Nested
    @DisplayName("printWinners method")
    class PrintWinnersMethodTest {

        @Test
        @DisplayName("Prints single winner")
        void printWinners_shouldPrintSingleWinner() {
            List<String> winners = Arrays.asList("pobi");

            OutputView.printWinners(winners);

            assertThat(outputStream.toString().trim())
                .isEqualTo("최종 우승자 : pobi");
        }

        @Test
        @DisplayName("Prints multiple winners with comma separation")
        void printWinners_shouldPrintMultipleWinners() {
            List<String> winners = Arrays.asList("pobi", "woni", "jun");

            OutputView.printWinners(winners);

            assertThat(outputStream.toString().trim())
                .isEqualTo("최종 우승자 : pobi, woni, jun");
        }

        @Test
        @DisplayName("Prints two winners")
        void printWinners_shouldPrintTwoWinners() {
            List<String> winners = Arrays.asList("pobi", "woni");

            OutputView.printWinners(winners);

            assertThat(outputStream.toString().trim())
                .isEqualTo("최종 우승자 : pobi, woni");
        }
    }
}