package racingcar.interfaces.adapter.inbound;

import racingcar.application.port.inbound.CreateCarUseCase;
import racingcar.application.port.inbound.RacingUseCase;
import racingcar.domain.car.Cars;
import racingcar.domain.race.RaceResult;
import racingcar.domain.race.TryCount;
import racingcar.interfaces.adapter.outbound.DtoMapper;
import racingcar.interfaces.adapter.outbound.OutputView;
import racingcar.interfaces.adapter.outbound.RaceResultDto;


public class RacingCarController {
    private final CreateCarUseCase createCarUseCase;
    private final RacingUseCase racingUseCase;
    private final RequestReader requestReader;
    private final OutputView outputView;
    private final DtoMapper dtoMapper;

    public RacingCarController(CreateCarUseCase createCarUseCase, RacingUseCase racingUseCase, RequestReader requestReader, OutputView outputView, DtoMapper dtoMapper) {
        this.createCarUseCase = createCarUseCase;
        this.racingUseCase = racingUseCase;
        this.requestReader = requestReader;
        this.outputView = outputView;
        this.dtoMapper = dtoMapper;
    }
    public void run() {
        Cars cars = createCars();
        TryCount tryCount = createTryCount();
        RaceResult raceResult = racingUseCase.process(cars, tryCount);
        RaceResultDto dto = dtoMapper.toDto(raceResult);
        outputView.racingInfo(dto);

    }
    private Cars createCars() {
        outputView.racingCarNamePrompt();
        String prompt = requestReader.prompt();
        return createCarUseCase.process(prompt);
    }
    private TryCount createTryCount() {
        outputView.racingCarMovePrompt();
        String prompt = requestReader.prompt();
        return TryCount.of(prompt);
    }
}

