package racingcar.bootstrap;

import racingcar.application.port.inbound.CreateCarUseCase;
import racingcar.application.port.inbound.RacingUseCase;
import racingcar.application.port.inbound.StartRaceUseCase;
import racingcar.application.port.outbound.MoveGenerator;
import racingcar.application.service.StartRaceService;
import racingcar.domain.car.Name;
import racingcar.domain.race.RaceExecutor;
import racingcar.interfaces.adapter.inbound.controller.RacingCarController;
import racingcar.interfaces.adapter.inbound.input.RaceConsoleInput;
import racingcar.interfaces.adapter.inbound.reader.ConsoleRequestReader;
import racingcar.interfaces.adapter.inbound.reader.RequestReader;
import racingcar.interfaces.adapter.inbound.parse.Parser;
import racingcar.interfaces.adapter.inbound.parse.RaceExecutorParser;
import racingcar.application.service.CreateCarService;
import racingcar.application.service.RacingService;
import racingcar.domain.car.MovePolicy;
import racingcar.domain.car.ThresholdMovePolicy;
import racingcar.interfaces.adapter.inbound.parse.CarNamesParser;
import racingcar.domain.race.service.RacingProcess;
import racingcar.infrastructure.random.RandomMoveGenerator;
import racingcar.interfaces.adapter.outbound.DtoMapper;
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
    private static final Parser<List<Name>> carNamesParser = new CarNamesParser();
    private static final Parser<RaceExecutor> raceExecutorParser = new RaceExecutorParser();
    private static final RaceConsoleInput raceConsoleInput = new RaceConsoleInput(requestReader, carNamesParser, raceExecutorParser);


    // adapter outbound
    private static final WinnersFormatter winnersFormatter = new WinnersFormatter();
    private static final DtoMapper dtoMapper = new DtoMapper(winnersFormatter);
    private static final ConsoleRacePresenter consoleRacePresenter = new ConsoleRacePresenter(dtoMapper);

    // UseCase
    private static final CreateCarUseCase createCarUseCase = new CreateCarService();
    private static final RacingUseCase racingUseCase = new RacingService(moveGenerator, movePolicy, racingProcess);
    private static final StartRaceUseCase startRaceUseCase = new StartRaceService(createCarUseCase, racingUseCase);


    public static RacingCarController racingCarController() {
        return new RacingCarController(raceConsoleInput, startRaceUseCase, consoleRacePresenter);
    }
}
