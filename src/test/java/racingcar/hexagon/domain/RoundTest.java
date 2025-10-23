package racingcar.hexagon.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RoundTest {
    private Round round;

    @BeforeEach
    void setUp() {
        round = new Round(3);
    }

    @Test
    void 음수라운드_오류발생() {
        assertThatThrownBy(() -> Round.of(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 증가시킨다() {
        Round increased = round.increase();
        assertThat(increased.value()).isGreaterThan(round.value());
    }
}