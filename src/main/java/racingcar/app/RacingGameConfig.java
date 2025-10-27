package racingcar.app;

import java.util.List;
import racingcar.parser.Parser;
import racingcar.phase.Phase;
import racingcar.phase.RacePhase;
import racingcar.util.printer.Printer;
import racingcar.util.reader.Reader;

public class RacingGameConfig {

    public RacingApplication racingApplication() {
        Reader reader = new Reader();
        Parser parser = new Parser();
        Printer printer = new Printer();
        List<Phase> phaseList = List.of(
                new RacePhase(printer)
        );

        RacingProcessor racingProcessor = new RacingProcessor(phaseList);

        return new RacingApplication(
                reader,
                parser,
                racingProcessor,
                printer
        );
    }

}
