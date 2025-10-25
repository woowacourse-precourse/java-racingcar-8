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
import racingcar.hexagon.domain.Rounds;
import racingcar.hexagon.domain.Vehicle;

public class RaceSystemOutputPrinterTest {
    private Race race;

    @BeforeEach
    void setUp() {
        record();

        Driver moveDriver = Vehicle::move;
        Driver stopDriver = Vehicle::stop;

        Cars cars = new Cars();
        cars.append(Car.of(new Name("John"), moveDriver));
        cars.append(Car.of(new Name("Arya"), stopDriver));
        cars.append(Car.of(new Name("Sansa"), moveDriver));

        race = Race.init(Rounds.of(3), cars);
    }

    @AfterEach
    void tearDown() {
        finish();
    }

    @Test
    void 레이스_시작() {

        RaceSystemOutputPrinter printer = new RaceSystemOutputPrinter();

        printer.publishStart(race);
        assertThat(output()).contains("\n실행결과\n");
    }

    @Test
    void 레이스_중계() {

        RaceSystemOutputPrinter printer = new RaceSystemOutputPrinter();
        StringBuilder expectedOutput = new StringBuilder();

        race.progressRound();
        printer.relayScores(race);

        expectedOutput.append("John : -\nArya : \nSansa : -\n\n");
        assertThat(output()).contains(expectedOutput.toString());

        race.progressRound();
        printer.relayScores(race);

        expectedOutput.append("John : --\nArya : \nSansa : --\n\n");
        assertThat(output()).contains(expectedOutput.toString());

        race.progressRound();
        printer.relayScores(race);

        expectedOutput.append("John : ---\nArya : \nSansa : ---\n\n");
        assertThat(output()).contains(expectedOutput.toString());
    }

    @Test
    void 레이스_종료() {

        RaceSystemOutputPrinter printer = new RaceSystemOutputPrinter();

        race.progressRound();
        race.progressRound();
        race.progressRound();

        printer.announceWinner(race);
        assertThat(output()).contains("최종 우승자 : John, Sansa\n");
    }
}
