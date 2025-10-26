package racingcar.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.application.dto.RaceResultDto;
import racingcar.domain.policy.MoveStrategy;

public class RacingGameServiceTest {
    private RacingGameService service;
    private List<String> namesTwo;
    private List<String> namesThree;

    @BeforeEach
    void setUp() {
        service = new RacingGameService();
        namesTwo = Arrays.asList("pobi", "wooni");
        namesThree = Arrays.asList("pobi", "wooni", "bezzi");
    }

    @Test
    void 여러_라운드_후_단일_우승자() {
        int rounds = 3;
        MoveStrategy onlyPobi = c -> c.getName().equals("pobi");

        RaceResultDto result = service.run(namesThree, rounds, onlyPobi);

        assertThat(result.winners()).containsExactly("pobi");
    }

    @Test
    void 여러_라운드_후_복수_우승자() {
        int rounds = 2;
        MoveStrategy always = c -> true;

        RaceResultDto result = service.run(namesTwo, rounds, always);

        assertThat(result.winners()).containsExactlyInAnyOrder("pobi", "wooni");
        assertThat(result.roundsStatus()).hasSize(2);
        assertThat(result.roundsStatus().get(1).get(0).position()).isEqualTo(2);
    }

    @Test
    void 잘못된_라운드_예외_발생() {
        assertThrows(IllegalArgumentException.class, () -> service.run(namesTwo, 0, car -> true));
    }

    @Test
    void 이동_전략_누락_예외_발생() {
        assertThrows(IllegalArgumentException.class, () -> service.run(namesTwo, 1, null));
    }
}
