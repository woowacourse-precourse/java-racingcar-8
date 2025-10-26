package racingcar.service;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.common.policy.MovePolicy;
import racingcar.model.Race;

public class RacingServiceTest {

    static final class AlwaysMoves implements MovePolicy {
        @Override
        public boolean movable() {
            return true;
        }
    }

    private final RacingService service = new RacingService();

    @Test
    @DisplayName("쉼표 구분 입력을 파싱하여 Race를 생성한다(양수 라운드)")
    void createRace_parses_and_constructs() {
        Race race = service.createRace("pobi, woni , jun", "3");
        assertThat(service.hasNextRound(race)).isTrue();
        assertThat(service.getCurrentRaceStatus(race).statuses()).hasSize(3);
    }

    @Test
    @DisplayName("라운드 루프 진행 후 winners 반환")
    void round_loop_and_winners() {
        Race race = service.createRace("a,b", "2");

        while (service.hasNextRound(race)) {
            service.proceedOneRound(race, new AlwaysMoves());
        }
        assertThat(service.hasNextRound(race)).isFalse();
        assertThat(service.getWinners(race)).containsExactlyInAnyOrder("a", "b");
    }
}
