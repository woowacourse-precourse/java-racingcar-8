package racingcar.interfaces.adapter.inbound;

import racingcar.application.port.inbound.CreateCarUseCase;
import racingcar.application.port.inbound.RacingUseCase;
import racingcar.domain.car.Cars;
import racingcar.domain.race.RaceResult;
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
        String carNameData = carNamePrompt();
        Cars cars = createCarUseCase.process(carNameData);
        int tryCount = carMovePrompt();
        RaceResult raceResult = racingUseCase.process(cars, tryCount);
        RaceResultDto dto = dtoMapper.toDto(raceResult);
        outputView.racingInfo(dto);

    }
    private String carNamePrompt() {
        outputView.racingCarNamePrompt();
        return requestReader.prompt();
    }
    private int carMovePrompt() {
        outputView.racingCarMovePrompt();
        String data = requestReader.prompt();
        return InputHandler.parseInt(data);

    }
}

