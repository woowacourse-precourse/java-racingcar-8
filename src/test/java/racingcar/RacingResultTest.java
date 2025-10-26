package racingcar;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;


public class RacingResultTest {
    @Test
    void 공동우승자를판별한다() {
        Car pobi = new Car("pobi");
        Car jun = new Car("jun");

        pobi.move(5);
        jun.move(5);

        String winners = RacingResult.winners(List.of(pobi, jun));

        assertThat(winners).isEqualTo("pobi, jun");
    }
}