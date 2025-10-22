package racingcar;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class OutputTest {

    @Test
    public void playRoundResultTest() {
        List<Pair<String, Integer>> cars = new ArrayList<>();
        cars.add(new Pair<>("pobi", 3));
        cars.add(new Pair<>("woni", 1));
        cars.add(new Pair<>("jun", 0));

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        System.setOut(new PrintStream(baos));
        Output.printRoundResult(cars);

        String expected = String.join(System.lineSeparator(), "pobi : ---", "woni : -", "jun : ", "");
        assertThat(baos.toString()).isEqualTo(expected);
    }
}
