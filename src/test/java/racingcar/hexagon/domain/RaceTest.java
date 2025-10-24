package racingcar.hexagon.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static racingcar.hexagon.domain.Round.of;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RaceTest {
    private final Cars cars = new Cars();
    private Race race;

    @BeforeEach
    void setUp() {
        Driver moveDriver = Vehicle::move;
        Driver stopDriver = Vehicle::stop;

        cars.append(Car.of(Name.of("John"), moveDriver));
        cars.append(Car.of(Name.of("Arya"), stopDriver));

        Round totalRound = of(3);
        race = Race.of(Rounds.of(totalRound), cars);

    }

    @Test
    void 레이스_초기화한다() {
        Cars cars = race.getCars();

        assertThat(race.isStarted()).isFalse();
        assertThat(race.getTotalRound()).isEqualTo(of(3));
        assertThat(cars.size()).isEqualTo(2);
    }

    @Test
    void 레이스_차_목록_깊은복사된다() {

        Cars originCars = race.getCars();
        Cars otherCars = race.getCars();

        Car originFirst = originCars.get(0);
        Car otherFirst = otherCars.get(1);

        originFirst.move();

        Distance firstCarDistance = originFirst.getDistance();
        Distance otherCarDistance = otherFirst.getDistance();

        assertThat(firstCarDistance).isNotEqualTo(otherCarDistance);
    }

    @Test
    void 경기_깊은복사된다() {

        Race copied = race.copy();

        Cars originCars = race.getCars();
        Cars copiedCars = copied.getCars();

        assertThat(originCars.size()).isEqualTo(copiedCars.size());
    }

    @Test
    void 경기를_진행한다() {
        race.progressRound();

        Round roundCount = race.getRoundCount();

        Cars cars = race.getCars();
        Car johnCar = cars.get(0);
        Car aryaCar = cars.get(1);

        assertThat(roundCount).isEqualTo(of(1));
        assertThat(johnCar.getDistance()).isEqualTo(Distance.of(1));
        assertThat(aryaCar.getDistance()).isEqualTo(Distance.of(0));
    }

    @Test
    void 경기를_끝까지_진행할_수_있다() {
        while (!race.isFinished()) {
            race.progressRound();
        }

        Cars cars = race.getCars();
        Car first = cars.get(0);
        Car last = cars.get(1);

        Cars winners = race.getWinners();

        assertThat(first.getDistance()).isEqualTo(Distance.of(3));
        assertThat(last.getDistance()).isEqualTo(Distance.of(0));
        assertThat(winners.size()).isEqualTo(1);
        assertThat(winners.get(0)).isEqualTo(first);

    }

    @Test
    void 경기를_끝까지_진행하고_중복승자를_가져온다() {
        Cars cars = new Cars();
        cars.append(Car.of(Name.of("John"), Vehicle::move));
        cars.append(Car.of(Name.of("Arya"), Vehicle::stop));
        cars.append(Car.of(Name.of("Sansa"), Vehicle::move));

        Round totalRound = of(3);
        Rounds rounds = Rounds.of(totalRound);

        Race race = Race.of(rounds, cars);

        while (!race.isFinished()) {
            race.progressRound();
        }

        Cars winners = race.getWinners();

        Cars carsAfterFinish = race.getCars();
        Car first = carsAfterFinish.get(0);
        Car last = carsAfterFinish.get(2);

        assertThat(winners.size()).isEqualTo(2);

        assertThat(winners.get(0)).isEqualTo(first);
        assertThat(winners.get(1)).isEqualTo(last);

        assertThat(first.getDistance()).isEqualTo(Distance.of(3));
        assertThat(last.getDistance()).isEqualTo(Distance.of(3));
    }

}
