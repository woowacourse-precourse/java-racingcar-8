package racingcar.domain.car;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CarDistanceTest {

    @Test
    void 자동차_거리_객체_생성() {
        // given
        final Integer value = 1;

        // when
        final CarDistance distance = new CarDistance(value);

        // then
        assertThat(distance.getValue()).isEqualTo(1);
    }

    @Test
    void 자동차_전진() {
        // given
        final CarDistance distance = new CarDistance(0);

        // when
        distance.forward();

        // then
        assertThat(distance.getValue()).isEqualTo(1);
    }

    @Test
    void 예외_자동차_거리가_0보다_작은_객체_생성() {
        // given
        final Integer value = -1;

        // when & then
        assertThatThrownBy(() -> new CarDistance(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 거리가 0보다 작을 수 없습니다.");
    }
}