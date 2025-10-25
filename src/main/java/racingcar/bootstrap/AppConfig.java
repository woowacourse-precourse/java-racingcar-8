package racingcar.bootstrap;

import racingcar.application.port.inbound.CreateCarUseCase;
import racingcar.application.port.inbound.RacingUseCase;
import racingcar.application.port.outbound.MoveGenerator;
import racingcar.interfaces.adapter.inbound.controller.RacingCarController;
import racingcar.interfaces.adapter.inbound.input.RaceConsoleInput;
import racingcar.interfaces.adapter.inbound.input.RaceInput;
import racingcar.interfaces.adapter.inbound.reader.ConsoleRequestReader;
import racingcar.interfaces.adapter.inbound.reader.RequestReader;
import racingcar.interfaces.adapter.inbound.parse.Parser;
import racingcar.interfaces.adapter.inbound.parse.TryCountParser;
import racingcar.interfaces.adapter.outbound.output.RacePresenter;
import racingcar.application.service.CreateCarService;
import racingcar.application.service.RacingService;
import racingcar.domain.car.MovePolicy;
import racingcar.domain.car.ThresholdMovePolicy;
import racingcar.interfaces.adapter.inbound.parse.CarNamesParser;
import racingcar.domain.race.service.RacingProcess;
import racingcar.infrastructure.random.RandomMoveGenerator;
import racingcar.interfaces.adapter.outbound.WinnersFormatter;
import racingcar.interfaces.adapter.outbound.output.ConsoleRacePresenter;

import java.util.List;

public class AppConfig {
    // DomainBusiness
    private static final MovePolicy movePolicy = new ThresholdMovePolicy();
    private static final RacingProcess racingProcess = new RacingProcess();

    // Infrastructure
    private static final MoveGenerator moveGenerator = new RandomMoveGenerator();

    // adapter inbound
    private static final RequestReader requestReader = new ConsoleRequestReader();
    private static final Parser<List<String>> carNamesParser = new CarNamesParser();
    private static final Parser<Integer> tryCountParser = new TryCountParser();
    private static final RaceInput raceInput = new RaceConsoleInput(requestReader, carNamesParser, tryCountParser);


    // adapter outbound
    private static final WinnersFormatter winnersFormatter = new WinnersFormatter();
    private static final RacePresenter consoleRacePresenter = new ConsoleRacePresenter(winnersFormatter);

    // UseCase
    private static final CreateCarUseCase createCarUseCase = new CreateCarService();
    private static final RacingUseCase racingUseCase = new RacingService(moveGenerator, movePolicy, racingProcess);


    public static RacingCarController racingCarController() {
        return new RacingCarController(raceInput, createCarUseCase, racingUseCase, consoleRacePresenter);
    }
}
