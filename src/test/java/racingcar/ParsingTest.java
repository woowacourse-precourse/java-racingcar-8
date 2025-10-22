package racingcar;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

public class ParsingTest {

    @Test
    public void parseCarsTest() {
        String cars = "pobi,woni,jun";
        List<Pair<String, Integer>> carsArray = Parsing.parseCars(cars);

        assertThat(carsArray.get(0).first).isEqualTo("pobi");
        assertThat(carsArray.get(1).first).isEqualTo("woni");
        assertThat(carsArray.get(2).first).isEqualTo("jun");

    }

    @Test
    public void parseTimesTest() {
        String times = "10";
        int number = Parsing.parseTimes(times);
        assertThat(number).isEqualTo(10);
    }
}
