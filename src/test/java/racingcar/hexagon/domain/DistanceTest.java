package racingcar.hexagon.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class DistanceTest {

    @Test
    void 음수_오류발생() {
        assertThatThrownBy(() -> new Distance(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 증가시킨다() {
        Distance distance = Distance.ZERO;
        Distance increased = distance.increase();

        assertThat(increased.value()).isGreaterThan(distance.value());
    }

}