// src/test/java/racingcar/view/NewlineRuleTest.java
package racingcar.view;

import static org.assertj.core.api.Assertions.*;
import java.io.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.domain.CarSnapshot;

class NewlineRuleTest {
    @Test
    void 라운드_사이만_공백_1줄_마지막엔_없음() {
        PrintStream original = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(baos));
        try {
            ConsoleOutput out = new ConsoleOutput();

            var r1 = List.of(new CarSnapshot("pobi", 1), new CarSnapshot("woni", 0));
            var r2 = List.of(new CarSnapshot("pobi", 1), new CarSnapshot("woni", 1));

            out.printRound(r1);
            System.out.println();
            out.printRound(r2);
            out.printWinners(List.of("pobi", "woni"));

        } finally {
            System.setOut(original);
        }

        String nl = System.lineSeparator();
        String expected = String.join(nl,
                "pobi : -",
                "woni : ",
                "",
                "pobi : -",
                "woni : -",
                "최종 우승자 : pobi, woni"
        );
        assertThat(baos.toString().trim()).isEqualTo(expected);
    }
}