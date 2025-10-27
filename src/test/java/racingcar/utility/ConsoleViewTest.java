package racingcar.utility;

import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class ConsoleViewTest {

    private PrintStream standardOut;
    private OutputStream captor;

    @BeforeEach
    protected final void init() {
        standardOut = System.out;
        captor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captor));
    }

    @AfterEach
    protected final void printOutput() {
        System.setOut(standardOut);
    }

    protected final String output() {
        return captor.toString().trim();
    }

    @Test
    void 자동차_이름_입력_안내문구를_정확하게_출력() {
        runPromptCarNames("pobi");
        assertThat(output()).contains("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    @Test
    void 자동차_이름_입력_값을_그대로_반환() {
        String result = runPromptCarNames("pobi,woni,jun");
        assertThat(result).isEqualTo("pobi,woni,jun");
    }

    @Test
    void 경주_스텝_횟수_입력_안내문구를_정확하게_출력() {
        runPromptMoveCount("3");
        assertThat(output()).contains("시도할 횟수는 몇 회인가요?");
    }

    @Test
    void 경주_스텝_입력_값을_그대로_반환() {
        String result = runPromptCarNames("5");
        assertThat(result).isEqualTo("5");
    }

    @Test
    void 레이스_상태_출력() {
        List<String> statusLines = java.util.List.of(
                "pobi : ---",
                "woni : --",
                "jun : ----"
        );

        ConsoleView.printRaceStatus(statusLines);

        assertThat(output())
                .contains("pobi : ---")
                .contains("woni : --")
                .contains("jun : ----");
    }

    @Test
    void 단독_우승자_출력() {

        List<String> winners = java.util.List.of("pobi");

        ConsoleView.printWinner(winners);

        assertThat(output()).contains("최종 우승자 : pobi");
    }

    @Test
    void 공동_우승자_출력() {

        List<String> winners = java.util.List.of("pobi", "jun");

        ConsoleView.printWinner(winners);

        assertThat(output()).contains("최종 우승자 : pobi, jun");
    }

    protected final String runPromptCarNames(final String... args) {
        String result;
        try {
            command(args);
            result = ConsoleView.promptCarNames();
        } finally {
            Console.close();
        }
        return result;
    }

    protected final String runPromptMoveCount(final String... args) {
        String result;
        try {
            command(args);
            result = ConsoleView.promptMoveCount();
        } finally {
            Console.close();
        }
        return result;
    }

    private void command(final String... args) {
        final byte[] buf = String.join("\n", args).getBytes();
        System.setIn(new ByteArrayInputStream(buf));
    }
}
