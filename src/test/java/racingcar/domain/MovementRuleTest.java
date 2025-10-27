package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.port.NumberGenerator;

class MovementRuleTest {

    static final class FakeGen implements NumberGenerator {
        private final int[] seq; private int i = 0;
        FakeGen(int... seq) { this.seq = seq; }
        @Override public int pick0to9() { return seq[i++ % seq.length]; }
    }

    @Test
    void 값이_4_미만이면_정지_4_이상이면_전진_라운드1() {
        Cars cars = new Cars(List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni"))
        ));
        Race race = new Race(cars);

        race.run(1, new FakeGen(3, 4));

        assertThat(cars.asList().get(0).position()).isEqualTo(0);
        assertThat(cars.asList().get(1).position()).isEqualTo(1);
        assertThat(cars.winners()).containsExactly("woni");
    }

    @Test
    void 여러_라운드에서도_규칙이_적용된다() {
        Cars cars = new Cars(List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni"))
        ));
        Race race = new Race(cars);

        race.run(2, new FakeGen(4, 0, 3, 9));

        assertThat(cars.asList().get(0).position()).isEqualTo(1);
        assertThat(cars.asList().get(1).position()).isEqualTo(1);
        assertThat(cars.winners()).containsExactlyInAnyOrder("pobi", "woni");
    }
}