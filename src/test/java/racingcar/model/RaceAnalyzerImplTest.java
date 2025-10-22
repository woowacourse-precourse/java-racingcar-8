package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class RaceAnalyzerImplTest {
    private final RaceAnalyzer raceAnalyzer = new RaceAnalyzerImpl();

    @Test
    void 가장_이동을_많이_한_자동차의_이름을_반환한다() {
        // given: carA가 1등인 상황
        String winnerName = "carA";
        Cars cars = new Cars(List.of(winnerName, "carB", "carC"));
        forwardCarByName(cars, winnerName);

        // when
        List<String> winnerNames = raceAnalyzer.getWinnerNames(cars);

        // then
        assertThat(winnerNames).containsExactly(winnerName);
    }

    @Test
    void 가장_이동을_많이_한_자동차라_여럿이라면_해당_자동차를_모두_반환한다() {
        // given: carA와 carB가 동점으로 1등인 상황
        String winnerNameA = "carA";
        String winnerNameB = "carB";
        Cars cars = new Cars(List.of(winnerNameA, winnerNameB, "carC"));
        forwardCarByName(cars, winnerNameA);
        forwardCarByName(cars, winnerNameB);

        // when
        List<String> winnerNames = raceAnalyzer.getWinnerNames(cars);

        // then
        assertThat(winnerNames).containsExactlyInAnyOrder(winnerNameA, winnerNameB);
    }

    private void forwardCarByName(Cars cars, String name) {
        cars.stream()
                .filter(car -> car.getName().equals(name))
                .forEach(Car::forward);
    }
}
