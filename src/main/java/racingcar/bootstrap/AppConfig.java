package racingcar.bootstrap;

import racingcar.application.port.inbound.CreateCarUseCase;
import racingcar.application.port.inbound.RacingUseCase;
import racingcar.application.port.outbound.MoveGenerator;
import racingcar.application.service.CreateCarService;
import racingcar.application.service.RacingService;
import racingcar.domain.car.MovePolicy;
import racingcar.domain.car.ThresholdMovePolicy;
import racingcar.interfaces.adapter.inbound.DelimiterParser;
import racingcar.domain.race.service.RacingProcess;
import racingcar.infrastructure.RandomMoveGenerator;
import racingcar.interfaces.adapter.inbound.ConsoleRequestReader;
import racingcar.interfaces.adapter.inbound.RacingCarController;
import racingcar.interfaces.adapter.inbound.RequestReader;
import racingcar.interfaces.adapter.outbound.DtoMapper;
import racingcar.interfaces.adapter.outbound.OutputView;

public class AppConfig {
    // DomainBusiness
    private static final DelimiterParser delimiterParser = new DelimiterParser();
    private static final MovePolicy movePolicy = new ThresholdMovePolicy();
    private static final RacingProcess racingProcess = new RacingProcess();

    // Infrastructure
    private static final MoveGenerator moveGenerator = new RandomMoveGenerator();

    // adapter inbound
    private static final RequestReader requestReader = new ConsoleRequestReader();


    // adapter outbound
    private static final DtoMapper dtoMapper = new DtoMapper();
    private static final OutputView outputView = new OutputView();

    // UseCase
    private static final CreateCarUseCase createCarUseCase = new CreateCarService(delimiterParser);
    private static final RacingUseCase racingUseCase = new RacingService(moveGenerator, movePolicy, racingProcess);


    public static RacingCarController racingCarController() {
        return new RacingCarController(createCarUseCase, racingUseCase, requestReader, outputView, dtoMapper);
    }
}
