package racingcar.hexagon.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RaceTest {
    private final Cars cars = new Cars();
    private Race race;
    private Car john;
    private Car arya;

    @BeforeEach
    void setUp() {
        Driver moveDriver = Vehicle::move;
        Driver stopDriver = Vehicle::stop;

        john = Car.newOf(new Name("John"), moveDriver);
        arya = Car.newOf(new Name("Arya"), stopDriver);

        cars.add(john);
        cars.add(arya);

        race = Race.newOf(new Turn(3), cars);

    }

    @Test
    void 레이스_초기화한다() {
        Cars cars = race.getCars();

        assertThat(race.getTurn()).isEqualTo(new Turn(3));
        assertThat(cars.size()).isEqualTo(2);
    }

    @Test
    void 경기_깊은복사된다() {

        Race copied = race.copy();

        Cars originCars = race.getCars();
        Cars copiedCars = copied.getCars();

        Car testCar = Car.newOf(new Name("Rob"), Vehicle::move);
        copiedCars.add(testCar);

        assertThat(originCars.size()).isNotEqualTo(copiedCars.size());
    }

    @Test
    void 경기를_진행한다() {
        race.advance();

        Turn turn = race.getTurn();

        assertThat(turn).isEqualTo(new Turn(2));
        assertThat(john.getDistance()).isEqualTo(new Distance(1));
        assertThat(arya.getDistance()).isEqualTo(new Distance(0));
    }

    @Test
    void 경기를_끝까지_진행할_수_있다() {
        while (race.isAdvanceable()) {
            race.advance();
        }

        Cars winners = race.getCars().getMaxDistance();

        assertThat(john.getDistance()).isEqualTo(new Distance(3));
        assertThat(arya.getDistance()).isEqualTo(new Distance(0));
        assertThat(winners.size()).isEqualTo(1);

    }

    @Test
    void 경기를_끝까지_진행하고_중복승자를_가져온다() {
        cars.add(Car.newOf(new Name("Sansa"), Vehicle::move));

        while (race.isAdvanceable()) {
            race.advance();
        }

        Cars winners = race.getCars().getMaxDistance();

        assertThat(winners.size()).isEqualTo(2);
    }

}
