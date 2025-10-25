package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Cars;
import racingcar.domain.rule.CarMovementRule;
import racingcar.domain.rule.MovementRule;
import racingcar.port.NumberPicker;
import racingcar.service.Race;
import racingcar.support.Validators;

import static org.assertj.core.api.Assertions.*;

import java.util.List;

@DisplayName("Race 서비스: 라운드 통합 검증")
public class RaceServiceTest {

    @Test
    @DisplayName("고정 난수 시퀀스로 라운드별 위치 누적을 검증한다")
    void verifiesRoundsWithFixedNumberSequence() {
        List<String> names = Validators.parseAndValidateNames("pobi,woni,jun");
        Cars cars = new Cars(names);
        MovementRule rule = new CarMovementRule(4);

        FixedNumberPicker picker = new FixedNumberPicker(4, 3, 9, 0, 7, 5);
        Race race = new Race(cars, rule, picker);

        var rounds = race.run(2);
        assertThat(rounds.get(0)).extracting(r -> r.name)
                .containsExactly("pobi", "woni", "jun");
        assertThat(rounds.get(0)).extracting(r -> r.position)
                .containsExactly(1, 0, 1);
        assertThat(rounds.get(1)).extracting(r -> r.position)
                .containsExactly(1, 1, 2);

        assertThat(race.getWinners()).containsExactly("jun");

    }

    private static class FixedNumberPicker implements NumberPicker {
        private final int[] seq;
        private int idx = 0;

        FixedNumberPicker(int... seq) {
            this.seq = seq;
        }

        @Override
        public int nextRace() {
            return seq[idx++ % seq.length];
        }
    }

}
