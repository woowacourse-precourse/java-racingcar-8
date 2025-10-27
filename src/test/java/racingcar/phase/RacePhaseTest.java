package racingcar.phase;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.RacingCar;
import racingcar.model.SimpleRacing;
import racingcar.util.printer.Printer;

class RacePhaseTest {

    private TestPrinter testPrinter;
    private RacePhase racePhase;

    @BeforeEach
    void setUp() {
        testPrinter = new TestPrinter();
        racePhase = new RacePhase(testPrinter);
    }

    @Test
    @DisplayName("start 메소드 호출시 run 메소드가 totalLap 횟수 만큼 반복된다.")
    void shouldRunExactlyTotalLapWhenRacingProvided() {
        // given
        List<RacingCar> racingCarList = List.of(
                new RacingCar("pony"),
                new RacingCar("won")
        );
        int totalLap = 5;
        TestRacing testRacing = new TestRacing(racingCarList, totalLap);

        testRacing.resetCounter();

        // when
        racePhase.start(testRacing);

        // then
        assertThat(testRacing.getCounter())
                .isEqualTo(5);
    }

    @Test
    @DisplayName("start 메소드 호출시 printLapa메소드가 totalLap 횟수 만큼 반복된다.")
    void shouldPrintExactlyTotalLapRacingWhenRacingProvided() {
        // given
        List<RacingCar> racingCarList = List.of(
                new RacingCar("pony"),
                new RacingCar("won")
        );
        int totalLap = 5;
        SimpleRacing racing = new SimpleRacing(racingCarList, totalLap);

        testPrinter.resetCounter();

        // when
        racePhase.start(racing);

        // then
        assertThat(testPrinter.getCounter())
                .isEqualTo(5);
    }

    private static class TestRacing extends SimpleRacing {

        private int counter = 0;

        public TestRacing(List<RacingCar> racingCarList, int totalLap) {
            super(racingCarList, totalLap);
        }

        @Override
        public void run() {
            counter++;
        }

        public int getCounter() {
            return counter;
        }

        public void resetCounter() {
            counter = 0;
        }
    }

    private static class TestPrinter extends Printer {
        private int counter = 0;

        @Override
        public void printLap(List<RacingCar> racingCarList) {
            counter++;
        }

        public int getCounter() {
            return counter;
        }

        public void resetCounter() {
            counter = 0;
        }
    }

}
