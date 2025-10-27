package racingcar.service;

import org.junit.jupiter.api.Test;
import racingcar.dto.RaceCommand;
import racingcar.dto.RaceResult;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RaceServiceTest {

    @Test
    void 항상_전진하는_전략으로_경주_테스트() {
        RaceService raceService = new RaceService(() -> 5);
        RaceCommand command = new RaceCommand(List.of("pobi", "woni"), 3);

        RaceResult result = raceService.race(command);

        assertThat(result.roundResults()).hasSize(3);
        assertThat(result.roundResults().get(2).players())
                .allMatch(player -> player.position() == 3);
    }

    @Test
    void 항상_정지하는_전략으로_경주_테스트() {
        RaceService raceService = new RaceService(() -> 2);
        RaceCommand command = new RaceCommand(List.of("pobi", "woni"), 3);

        RaceResult result = raceService.race(command);

        assertThat(result.roundResults()).hasSize(3);
        assertThat(result.roundResults().get(2).players())
                .allMatch(player -> player.position() == 0);
        assertThat(result.winners()).containsExactlyInAnyOrder("pobi", "woni");
    }

    @Test
    void 교대로_움직이는_전략으로_경주_테스트() {
        final int[] toggle = {5};
        RaceService raceService = new RaceService(() -> {
            int current = toggle[0];
            toggle[0] = (current == 5) ? 2 : 5;
            return current;
        });

        RaceCommand command = new RaceCommand(List.of("pobi", "woni"), 2);
        RaceResult result = raceService.race(command);

        assertThat(result.roundResults()).hasSize(2);
        // Round 1: pobi moves (5), woni moves (2)
        // Round 2: pobi moves (5), woni moves (2)
    }

    @Test
    void 우승자_결정_테스트() {
        int[] callCount = {0};
        RaceService raceService = new RaceService(() -> {
            callCount[0]++;
            // Round 1: car1=5(move), car2=3(stop)
            // Round 2: car1=5(move), car2=3(stop)
            // Result: car1=2, car2=0
            return (callCount[0] % 2 == 1) ? 5 : 3;
        });

        RaceCommand command = new RaceCommand(List.of("pobi", "woni"), 2);
        RaceResult result = raceService.race(command);

        assertThat(result.winners()).hasSize(1);
        assertThat(result.winners()).contains("pobi");
    }

    @Test
    void 기본_생성자로_생성한_서비스_실행_테스트() {
        // 랜덤 전략을 사용하므로 정확한 결과 예측 불가능
        // 단지 예외 없이 실행되는지만 확인
        RaceService raceService = new RaceService();
        RaceCommand command = new RaceCommand(List.of("pobi", "woni", "jun"), 5);

        RaceResult result = raceService.race(command);

        assertThat(result.roundResults()).hasSize(5);
        assertThat(result.winners()).isNotEmpty();
    }
}
