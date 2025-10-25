package racingcar.interfaces.adapter.inbound.controller;

import racingcar.application.port.inbound.CreateCarUseCase;
import racingcar.application.port.inbound.RacingUseCase;
import racingcar.interfaces.adapter.inbound.input.RaceInput;
import racingcar.interfaces.adapter.outbound.output.RacePresenter;
import racingcar.domain.car.Cars;
import racingcar.domain.race.RaceResult;
import racingcar.domain.race.TryCount;

import java.util.List;


public class RacingCarController {
    private final RaceInput raceInput;
    private final CreateCarUseCase createCarUseCase;
    private final RacingUseCase racingUseCase;
    private final RacePresenter racePresenter;

    public RacingCarController(RaceInput raceInput, CreateCarUseCase createCarUseCase, RacingUseCase racingUseCase, RacePresenter racePresenter) {
        this.raceInput = raceInput;
        this.createCarUseCase = createCarUseCase;
        this.racingUseCase = racingUseCase;
        this.racePresenter = racePresenter;
    }

    public void run() {
        Cars cars = createCars();
        TryCount tryCount = createTryCount();
        RaceResult raceResult = racingUseCase.process(cars, tryCount);
        racePresenter.racingResult(raceResult);
    }

    private Cars createCars() {
        racePresenter.carNamePrompt();
        List<String> carsData = raceInput.carsData();
        return createCarUseCase.process(carsData);
    }

    private TryCount createTryCount() {
        racePresenter.tryCountPrompt();
        int tryCountData = raceInput.tryCountData();
        return new TryCount(tryCountData);
    }
}

