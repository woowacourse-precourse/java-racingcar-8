package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.port.NumberGenerator;

class WinnersTest {
    static final class FakeGen implements NumberGenerator {
        private final int[] seq; private int i=0;
        FakeGen(int... s){ seq=s; }
        @Override public int pick0to9(){ return seq[i++ % seq.length]; }
    }

    @Test
    void 최종_위치_동점이면_모두_우승자_T005() {
        Cars cars = new Cars(List.of(new Car(new CarName("pobi")), new Car(new CarName("woni"))));
        Race race = new Race(cars);
        race.run(2, new FakeGen(4,0, 3,9));

        assertThat(cars.winners()).containsExactlyInAnyOrder("pobi","woni");
    }
}