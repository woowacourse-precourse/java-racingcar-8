package racingcar.app;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.*;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import racingcar.port.NumberGenerator;
import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;

class E2EControllerTest {

    static final class FakeGen implements NumberGenerator {
        private final int[] seq; private int i = 0;
        FakeGen(int... seq){ this.seq = seq; }
        @Override public int pick0to9(){ return seq[i++ % seq.length]; }
    }

    @Test
    void 단독_우승_시나리오() {
        String nl = System.lineSeparator();
        String input = String.join(nl, "pobi,woni", "1") + nl;

        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(baos));

            var controller = new RacingController(
                    new ConsoleInput(),
                    new ConsoleOutput(),
                    new FakeGen(4, 0)
            );
            controller.run();
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        String out = baos.toString();
        assertThat(out).contains("실행 결과");
        assertThat(out).contains("pobi : -");
        assertThat(out).contains("woni : ");
        assertThat(out).contains("최종 우승자 : pobi");
    }
}