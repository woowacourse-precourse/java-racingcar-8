// src/test/java/racingcar/domain/RaceSnapshotTest.java
package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.port.NumberGenerator;

class RaceSnapshotTest {
    static final class FakeGen implements NumberGenerator {
        private final int[] seq; private int i=0;
        FakeGen(int... s){ seq=s; }
        @Override public int pick0to9(){ return seq[i++ % seq.length]; }
    }

    @Test
    void 라운드마다_불변_스냅샷을_반환한다_T004() {
        Cars cars = new Cars(List.of(new Car(new CarName("pobi")), new Car(new CarName("woni"))));
        Race race = new Race(cars);
        var snaps = race.run(2, new FakeGen(3,4, 9,0));

        assertThat(snaps).hasSize(2);
        assertThat(snaps.get(0)).extracting(s -> s.name()).containsExactly("pobi","woni");
        assertThat(snaps.get(0)).extracting(s -> s.position()).containsExactly(0,1);
        assertThat(snaps.get(1)).extracting(s -> s.position()).containsExactly(1,1);
    }
}