package racingcar;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputViewTest {
    private OutputView outputView;
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        outputView = new OutputView();
        outputStream = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void 실행_결과_헤더_출력() {
        outputView.printResultHeader();
        assertThat(outputStream.toString()).contains("실행 결과");
    }

    @Test
    void 단독_우승자_출력() {
        outputView.printWinners(List.of("pobi"));
        assertThat(outputStream.toString()).isEqualTo("최종 우승자 : pobi\n");
    }

    @Test
    void 공동_우승자_출력() {
        outputView.printWinners(List.of("pobi", "jun"));
        assertThat(outputStream.toString()).isEqualTo("최종 우승자 : pobi, jun\n");
    }
}