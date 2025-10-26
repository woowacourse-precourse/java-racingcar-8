package racingcar.service;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class RaceServiceTest {

    @Test
    void 실행_결과_반환_형식() {
        RaceService raceService = new RaceService(List.of("pobi", "woni", "jun"));
        raceService.executeRound();
        assertThat(raceService.getResult())
                .contains("pobi", "woni", "jun", ":", "\n");
    }

    @Test
    void 우승자_반환() {
        RaceService raceService = new RaceService(List.of("pobi", "woni", "jun"));
        raceService.executeRound();
        assertThat(raceService.findWinners())
                .containsAnyOf("pobi", "woni", "jun");
    }
}