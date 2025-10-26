package racingcar.model;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RaceServiceTest {
    @Test
    @DisplayName("1라운드와 3라운드가 다른지 확인한다.")
    void raceStartTest() {
        RacingCars racingCars = RacingCars.from(List.of("pobi"));
        RaceService racing = new RaceService(3, racingCars);

        Map<Integer, String> results = racing.startRace();

        String firstRound = results.get(1);
        String lastRound = results.get(3);

        assertThat(firstRound).isNotSameAs(lastRound);
    }
}