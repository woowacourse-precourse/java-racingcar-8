package racingcar.service;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.domain.Racing;
import racingcar.controller.dto.RacingRequest;

class RacingServiceTest {
    RacingRequest request = new RacingRequest("10", "유어진,오찬욱");

    @Test
    void 공동_우승_처리() {
        RacingService service = RacingService.requestOf(request);
        List<String> winnerList = service.getWinnerNames().getNames();
        assertThat(winnerList).isEqualTo(List.of("유어진", "오찬욱"));
    }

    @Test
    void turn_증감_상태_확인() {
        RacingService service = RacingService.requestOf(request);
        service.processRacing();

        List<Racing> racingContainer = service.getRacingContainer();

        Racing result = racingContainer.getLast();

        assertThat(result.getNowTurn())
                .isEqualTo(9);
    }
}