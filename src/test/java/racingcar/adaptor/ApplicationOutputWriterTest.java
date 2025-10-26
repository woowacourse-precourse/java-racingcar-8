package racingcar.adaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static racingcar.helper.SystemOutputTestHelper.finish;
import static racingcar.helper.SystemOutputTestHelper.output;
import static racingcar.helper.SystemOutputTestHelper.record;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.hexagon.domain.Car;
import racingcar.hexagon.domain.Cars;
import racingcar.hexagon.domain.Driver;
import racingcar.hexagon.domain.Name;
import racingcar.hexagon.domain.Race;
import racingcar.hexagon.domain.Turn;
import racingcar.hexagon.domain.Vehicle;

public class ApplicationOutputWriterTest {
    private Race race;

    @BeforeEach
    void setUp() {
        record();

        Driver moveDriver = Vehicle::move;
        Driver stopDriver = Vehicle::stop;

        Cars cars = new Cars();
        cars = cars.add(Car.newOf(new Name("John"), moveDriver));
        cars = cars.add(Car.newOf(new Name("Arya"), stopDriver));
        cars = cars.add(Car.newOf(new Name("Sansa"), moveDriver));

        race = Race.newOf(new Turn(3), cars);
    }

    @AfterEach
    void tearDown() {
        finish();
    }

    @Test
    void 레이스_시작() {

        ApplicationOutputWriter printer = new ApplicationOutputWriter();

        printer.announceStart();
        assertThat(output()).contains("\n실행결과\n");
    }

    @Test
    void 레이스_중계() {

        ApplicationOutputWriter printer = new ApplicationOutputWriter();
        StringBuilder expectedOutput = new StringBuilder();

        race = race.advance();
        printer.relayScore(race);

        expectedOutput.append("John : -\nArya : \nSansa : -\n\n");
        assertThat(output()).contains(expectedOutput.toString());

        race = race.advance();
        printer.relayScore(race);

        expectedOutput.append("John : --\nArya : \nSansa : --\n\n");
        assertThat(output()).contains(expectedOutput.toString());

        race = race.advance();
        printer.relayScore(race);

        expectedOutput.append("John : ---\nArya : \nSansa : ---\n\n");
        assertThat(output()).contains(expectedOutput.toString());
    }

    @Test
    void 레이스_종료() {

        ApplicationOutputWriter printer = new ApplicationOutputWriter();

        race = race.advance();
        race = race.advance();
        race = race.advance();

        printer.announceResult(race);
        assertThat(output()).contains("최종 우승자 : John, Sansa\n");
    }
}
