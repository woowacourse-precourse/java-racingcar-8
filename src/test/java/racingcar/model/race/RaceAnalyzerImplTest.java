package racingcar.model.race;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.model.car.Car;
import racingcar.model.car.Cars;

class RaceAnalyzerImplTest {
    private final RaceAnalyzer raceAnalyzer = new RaceAnalyzerImpl();

    @Test
    void 가장_이동을_많이_한_자동차의_이름을_반환한다() {
        // given: winner가 1등인 상황
        Car winner = Car.from("carA");
        winner.forward();
        Cars cars = new Cars(List.of(winner, Car.from("carB"), Car.from("carC")));

        // when
        List<String> winnerNames = raceAnalyzer.getWinnerNames(cars);

        // then
        assertThat(winnerNames).containsExactly(winner.getName());
    }

    @Test
    void 가장_이동을_많이_한_자동차라_여럿이라면_해당_자동차를_모두_반환한다() {
        // given: winnerA와 winnerB가 동점으로 1등인 상황
        Car winnerA = Car.from("carA");
        Car winnerB = Car.from("carB");
        winnerA.forward();
        winnerB.forward();
        Cars cars = new Cars(List.of(winnerA, winnerB, Car.from("carC")));

        // when
        List<String> winnerNames = raceAnalyzer.getWinnerNames(cars);

        // then
        assertThat(winnerNames).containsExactlyInAnyOrder(winnerA.getName(), winnerB.getName());
    }
}
