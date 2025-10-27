package racingcar.domain;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class RaceTest {

    @Test
    void 시도횟수_0_예외() {
        assertThatThrownBy(() -> Race.of(List.of("a"), 0, () -> true))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 라운드_1회_진행과_우승자_동점() {
        var race = Race.of(List.of("pobi", "woni", "jun"), 1, () -> true); // 모두 전진
        race.playOneRound();
        assertThat(race.winners()).containsExactlyInAnyOrder("pobi", "woni", "jun");
    }

    @Test
    void 스냅샷_리스트_형태() {
        var race = Race.of(List.of("a", "b"), 1, new MoveStrategy() {
            int i;
            public boolean movable() { return (i++) % 2 == 0; }
        });
        race.playOneRound();
        assertThat(race.snapshot()).containsExactly("a : -", "b : ");
    }
}






