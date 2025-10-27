package racingcar.app;

import camp.nextstep.edu.missionutils.Console;
import racingcar.model.Racing;
import racingcar.parser.Parser;
import racingcar.util.printer.Printer;
import racingcar.util.reader.Reader;
import racingcar.util.reader.dto.RacingInputDto;

public class RacingApplication {

    private final Reader reader;
    private final Parser parser;
    private final RacingProcessor racingProcessor;
    private final Printer printer;

    public RacingApplication(
            Reader reader,
            Parser parser,
            RacingProcessor racingProcessor,
            Printer printer
    ) {
        this.reader = reader;
        this.parser = parser;
        this.racingProcessor = racingProcessor;
        this.printer = printer;
    }

    public void run() {
        RacingInputDto racingInputDto = reader.readRacingSetup();
        Racing racing = parser.parse(racingInputDto);
        racingProcessor.process(racing);
        printer.printResult(racing);
        cleanup();
    }

    private void cleanup() {
        Console.close();
    }

}
