package racingcar;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputViewTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void printRoundResult_출력결과확인() {
        OutputView outputView = new OutputView();
        List<Car> cars = List.of(
                new Car("pobi"),
                new Car("woni")
        );

        outputView.printRoundResult(cars);

        String printed = outContent.toString().trim();

        assertThat(printed).contains("pobi :");
        assertThat(printed).contains("woni :");
    }

    @Test
    void printWinners_출력결과확인() {
        OutputView outputView = new OutputView();
        outputView.printWinners(List.of("pobi", "woni"));

        String printed = outContent.toString().trim();

        assertThat(printed).isEqualTo("최종 우승자 : pobi, woni");
    }

    @Test
    void printRoundHeader_출력결과확인() {
        OutputView outputView = new OutputView();
        outputView.printRoundHeader();

        String printed = outContent.toString().trim();
        assertThat(printed).contains("실행 결과");
    }
}
