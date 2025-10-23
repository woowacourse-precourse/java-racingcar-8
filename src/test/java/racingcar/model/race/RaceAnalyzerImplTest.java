package racingcar.model.race;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.model.car.Car;
import racingcar.model.car.Cars;

class RaceAnalyzerImplTest {
    private final RaceAnalyzer raceAnalyzer = new RaceAnalyzerImpl();

    private Car carA;
    private Car carB;
    private Car carC;
    private Cars cars;

    @BeforeEach
    void initCars() {
        carA = Car.from("carA");
        carB = Car.from("carB");
        carC = Car.from("carC");
        cars = new Cars(List.of(carA, carB, carC));
    }

    @Test
    void 가장_이동을_많이_한_자동차의_이름을_반환한다() {
        // given: carA가 1등인 상황
        carA.forward();

        // when
        List<String> winnerNames = raceAnalyzer.getWinnerNames(cars);

        // then
        assertThat(winnerNames).containsExactly(carA.getName());
    }

    @Test
    void 가장_이동을_많이_한_자동차라_여럿이라면_해당_자동차들의_이름을_모두_반환한다() {
        // given: carA와 carB가 공동 1등인 상황
        carA.forward();
        carB.forward();

        // when
        List<String> winnerNames = raceAnalyzer.getWinnerNames(cars);

        // then
        assertThat(winnerNames).containsExactlyInAnyOrder(carA.getName(), carB.getName());
    }
}
