package racingcar.view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WinnerPrinterTest {

    private WinnerPrinter winnerPrinter;
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        winnerPrinter = new WinnerPrinter();
        outputStream = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("단독 우승: \"최종 우승자 : <자동차명>\" 형태")
    void print_SingleWinner() {
        // given
        List<String> winners = Arrays.asList("pobi");
        
        // when
        winnerPrinter.print(winners);
        
        // then
        String output = outputStream.toString().trim();
        assertThat(output).isEqualTo("최종 우승자 : pobi");
    }

    @Test
    @DisplayName("공동 우승: \"최종 우승자 : <자동차1>, <자동차2>\" 형태")
    void printWinners_Multiple() {
        // given
        List<String> winners = Arrays.asList("pobi", "woni");
        
        // when
        winnerPrinter.print(winners);
        
        // then
        String output = outputStream.toString().trim();
        assertThat(output).isEqualTo("최종 우승자 : pobi, woni");
    }

    @Test
    @DisplayName("출력 형식: \"최종 우승자 : \" 접두사 확인")
    void print_PrefixFormat() {
        // given
        List<String> winners = Arrays.asList("pobi");
        
        // when
        winnerPrinter.print(winners);
        
        // then
        String output = outputStream.toString().trim();
        assertThat(output).startsWith("최종 우승자 : ");
    }

    @Test
    @DisplayName("쉼표 구분: 공동 우승 시 쉼표와 공백으로 구분")
    void print_CommaSeparated() {
        // given
        List<String> winners = Arrays.asList("pobi", "woni", "jun");
        
        // when
        winnerPrinter.print(winners);
        
        // then
        String output = outputStream.toString().trim();
        assertThat(output).isEqualTo("최종 우승자 : pobi, woni, jun");
        assertThat(output).contains(", ");
    }
}
