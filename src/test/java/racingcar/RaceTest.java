package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Race;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RaceTest {

    @Test
    @DisplayName("Race 생성 시 이름 검증 및 초기 상태 확인")
    void race_initial_state() {
        List<String> names = List.of("pobi", "woni", "jun");
        Race race = new Race(names);

        for (Car c : race.getCars()) {
            assertThat(c.getPosition()).isZero();
        }

        assertThat(race.findWinners()).containsExactlyInAnyOrderElementsOf(names);
    }

    @Test
    @DisplayName("잘못된 이름이 포함되면 Race 생성 시 예외 발생")
    void invalid_name_throws_exception() {
        assertThatThrownBy(() -> new Race(List.of("abcdef", "pobi")))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
