package racingcar.interfaces.adapter.inbound;

import racingcar.application.port.inbound.CreateCarUseCase;
import racingcar.application.port.inbound.MoveUseCase;
import racingcar.domain.car.Cars;
import racingcar.interfaces.adapter.outbound.OutputView;
import racingcar.interfaces.adapter.outbound.RaceResultDto;


public class RacingCarController {
    private final CreateCarUseCase createCarUseCase;
    private final MoveUseCase moveUseCase;

    private final RequestReader requestReader;
    private final OutputView outputView;

    public RacingCarController(CreateCarUseCase createCarUseCase, MoveUseCase moveUseCase, RequestReader requestReader, OutputView outputView) {
        this.createCarUseCase = createCarUseCase;
        this.moveUseCase = moveUseCase;
        this.requestReader = requestReader;
        this.outputView = outputView;
    }
    public void run() {
        String carNameData = carNamePrompt();
        Cars cars = createCarUseCase.process(carNameData);
        int tryCount = carMovePrompt();
        RaceResultDto raceResultDto = moveUseCase.process(cars, tryCount);
        outputView.racingInfo(raceResultDto);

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

