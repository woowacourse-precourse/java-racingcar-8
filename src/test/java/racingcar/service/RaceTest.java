package racingcar.service;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.controller.dto.RaceResult;
import racingcar.domain.entity.Cars;
import racingcar.domain.vo.AttemptCount;
import racingcar.domain.vo.Name;
import racingcar.policy.MoveStrategy;
import racingcar.policy.RandomMoveStrategy;

class RaceTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    @DisplayName("RandomMoveStrategy + 경주 횟수 3회 -> 스냅샷 누적 및 우승자 검증")
    void 스냅샷_우승자_검증() {
        // given
        List<Name> names = List.of(new Name("A"), new Name("B"));
        Cars cars = Cars.from(names);
        MoveStrategy randomStrategy = new RandomMoveStrategy();
        Race race = new Race(cars, randomStrategy);
        AttemptCount attempts = new AttemptCount(3);

        assertRandomNumberInRangeTest(
                () -> {
                    // when
                    RaceResult result = race.play(attempts);

                    // then
                    assertThat(result.getSnapshots()).hasSize(3);

                    assertThat(result.getSnapshots().get(0).getStates())
                            .extracting(s -> s.getPosition())
                            .containsExactly(1, 0);

                    assertThat(result.getSnapshots().get(1).getStates())
                            .extracting(s -> s.getPosition())
                            .containsExactly(2, 0);

                    assertThat(result.getSnapshots().get(2).getStates())
                            .extracting(s -> s.getPosition())
                            .containsExactly(2, 1);

                    assertThat(result.getWinners()).containsExactly("A");
                },
                MOVING_FORWARD, STOP, MOVING_FORWARD, STOP, STOP, MOVING_FORWARD
        );
    }
}