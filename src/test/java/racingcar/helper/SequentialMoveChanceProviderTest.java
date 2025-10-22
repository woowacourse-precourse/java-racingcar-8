package racingcar.helper;

import static org.assertj.core.api.Assertions.assertThat;
import static racingcar.hexagon.domain.value.MovableState.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.hexagon.domain.value.MovableState;

public class SequentialMoveChanceProviderTest {
    @Test
    void 지정한대로_반환() {
        List<MovableState> states = List.of(STOP, MOVE, MOVE, STOP);
        SequentialMoveChanceProvider provider = SequentialMoveChanceProvider.provideOf(states);

        for (MovableState expected : states) {
            MovableState actual = provider.get();
            assertThat(actual).isEqualTo(expected);
        }
    }
}
