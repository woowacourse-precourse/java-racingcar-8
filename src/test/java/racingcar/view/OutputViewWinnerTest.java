// src/test/java/racingcar/view/OutputViewWinnersTest.java
package racingcar.view;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Cars;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputViewWinnersTest {

    private final PrintStream originalOut = System.out;
    private final ByteArrayOutputStream out = new ByteArrayOutputStream();

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("최종 우승자 출력 포맷: '최종 우승자 : a, b'")
    void printWinners_format() {
        System.setOut(new PrintStream(out));
        OutputView.printWinners(List.of("pobi", "jun"));
        String printed = out.toString().trim();
        assertThat(printed).isEqualTo("최종 우승자 : pobi, jun");
    }
}
