package racingcar.domain;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.function.IntSupplier;

import static org.assertj.core.api.Assertions.assertThat;

public class RacingTest {

    @Test
    void CarMoveAll() {
        Racing racing = new Racing();
        racing.setRandomSupplier(() -> 9); // 항상 4 이상 → 전진
        racing.start(List.of("pobi", "woni"), 3);

        assertThat(racing.getWinnersAsString()).isEqualTo("pobi, woni");
    }

    @Test
    void CarMoveSeveral() {
        Racing racing = new Racing();
        // 첫 번째 자동차만 전진하도록 조정
        racing.setRandomSupplier(new IntSupplier() {
            private int count = 0;
            @Override
            public int getAsInt() {
                return count++ % 2 == 0 ? 9 : 3;
            }
        });

        racing.start(List.of("pobi", "woni"), 2);
        assertThat(racing.getWinnersAsString()).isEqualTo("pobi");
    }
}