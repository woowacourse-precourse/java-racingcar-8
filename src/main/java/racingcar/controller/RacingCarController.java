package racingcar.controller;

import static racingcar.io.ViewConsole.printResult;
import static racingcar.io.ViewConsole.readCount;
import static racingcar.io.ViewConsole.readNames;
import static racingcar.parser.AttemptParser.parseAttempt;
import static racingcar.parser.NameParser.parseName;

import java.util.List;
import racingcar.repository.RaceHistory;
import racingcar.service.RacingCarService;

public class RacingCarController {

    private final RacingCarService racingCarService;

    public RacingCarController(RacingCarService racingCarService) {
        this.racingCarService = racingCarService;
    }

    public void gameStart() {
        List<String> names = parseName(readNames());

        Integer attempt = parseAttempt((readCount()));

        RaceHistory raceHistory = racingCarService.startRace(names, attempt);
        printResult(raceHistory);
    }

}
