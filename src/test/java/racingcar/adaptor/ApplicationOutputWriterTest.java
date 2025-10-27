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
    private ApplicationOutputWriter printer;
    private Race race;

    @BeforeEach
    void setUp() {
        record();

        race = getRace();
        printer = createRaceBroadCater();
    }

    @AfterEach
    void tearDown() {
        finish();
    }

    @Test
    void 레이스_시작() {
        printer.announceStart();
        assertThat(output()).contains("\n실행결과\n");
    }

    @Test
    void 레이스_중계() {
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
        race = race.advance();
        race = race.advance();
        race = race.advance();

        printer.announceResult(race);
        assertThat(output()).contains("최종 우승자 : John, Sansa\n");
    }

    private Race getRace() {
        Driver moveDriver = Vehicle::move;
        Driver stopDriver = Vehicle::stop;

        Cars cars = new Cars();
        cars = cars.add(Car.newOf(new Name("John"), moveDriver));
        cars = cars.add(Car.newOf(new Name("Arya"), stopDriver));
        cars = cars.add(Car.newOf(new Name("Sansa"), moveDriver));

        return Race.newOf(new Turn(3), cars);
    }

    private ApplicationOutputWriter createRaceBroadCater() {
        ScoreFormatter scoreFormatter = new ScoreFormatter();
        WinnerFormatter winnerFormatter = new WinnerFormatter();

        return new ApplicationOutputWriter(scoreFormatter, winnerFormatter);
    }
}
