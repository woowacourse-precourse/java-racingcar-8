package racingcar.hexagon.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RaceTest {
    private Cars cars = new Cars();
    private Race race;

    @BeforeEach
    void setUp() {
        Driver moveDriver = Vehicle::move;
        Driver stopDriver = Vehicle::stop;

        Car john = Car.newOf(new Name("John"), moveDriver);
        Car arya = Car.newOf(new Name("Arya"), stopDriver);

        cars = cars.add(john);
        cars = cars.add(arya);

        race = Race.newOf(new Turn(3), cars);

    }

    @Test
    void 레이스_초기화한다() {
        Cars cars = race.cars();

        assertThat(race.turn()).isEqualTo(new Turn(3));
        assertThat(cars.size()).isEqualTo(2);
    }


    @Test
    void 경기를_진행한다() {
        race = race.advance();

        Turn turn = race.turn();

        Cars cars = race.cars();

        Car john = cars.get(0);
        Car arya = cars.get(1);

        assertThat(turn).isEqualTo(new Turn(2));
        assertThat(john.distance()).isEqualTo(new Distance(1));
        assertThat(arya.distance()).isEqualTo(new Distance(0));
    }

    @Test
    void 경기를_끝까지_진행할_수_있다() {
        while (race.isAdvanceable()) {
            race = race.advance();
        }

        Cars cars = race.cars();
        Cars winners = cars.getHasMaxDistance();

        Car john = winners.get(0);
        Car arya = cars.get(1);

        assertThat(john.distance()).isEqualTo(new Distance(3));
        assertThat(arya.distance()).isEqualTo(new Distance(0));
        assertThat(winners.size()).isEqualTo(1);

    }

    @Test
    void 경기를_끝까지_진행하고_중복승자를_가져온다() {
        cars = cars.add(Car.newOf(new Name("Sansa"), Vehicle::move));

        race = Race.newOf(new Turn(3), cars);

        while (race.isAdvanceable()) {
            race = race.advance();
        }

        Cars winners = race.getWinners();

        assertThat(winners.size()).isEqualTo(2);
        assertThat(winners.toString()).contains("John", "Sansa");
    }

}
