package racingcar.phase;

import java.util.stream.IntStream;
import racingcar.model.Racing;
import racingcar.util.printer.Printer;

public class RacePhase implements Phase {

    private final Printer printer;

    public RacePhase(Printer printer) {
        this.printer = printer;
    }

    @Override
    public void start(Racing racing) {
        IntStream.range(0, racing.getTotalLap())
                .forEach(__ -> executeLap(racing));
    }

    private void executeLap(Racing racing) {
        racing.run();
        printer.printLap(racing.getRacingCarList());
    }

}
