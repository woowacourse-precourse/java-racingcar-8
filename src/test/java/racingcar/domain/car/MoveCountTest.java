package racingcar.domain.car;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
class MoveCountTest {

    @ParameterizedTest
    @DisplayName("전진_횟수_증가")
    @ValueSource(ints = {1, 3, 5})
    void 전진_횟수_증가(int n) {
        // give
        MoveCount moveCount = MoveCount.zero();

        // when
        for (int i = 0; i < n; i++) {
            moveCount = moveCount.increase();
        }

        // then
        assertThat(moveCount).isEqualTo(MoveCount.of(n));
        assertThat(moveCount.hashCode()).isEqualTo(MoveCount.of(n).hashCode());
    }

}
