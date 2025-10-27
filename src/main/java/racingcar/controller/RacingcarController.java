package racingcar.controller;

import racingcar.model.Car;
import racingcar.model.Record;
import racingcar.service.CarService;
import racingcar.service.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingcarController {

    private final CarService carService;
    private final RacingService racingService;
    private final InputView inputView;
    private final OutputView outputView;

    public RacingcarController(CarService carService, RacingService racingService, InputView inputView, OutputView outputView) {
        this.carService = carService;
        this.racingService = racingService;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        String carNames = inputView.readCarNames();
        int rounds = inputView.readRounds();

        List<Car> cars = carService.parseCars(carNames);

        List<Record> records = racingService.start(rounds, cars);
        List<String> winners = racingService.getWinners(records.getLast());

        outputView.printReport(records);
        outputView.printWinners(winners);
    }
}