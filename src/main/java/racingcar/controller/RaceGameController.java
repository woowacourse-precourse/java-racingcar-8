package racingcar.controller;

import java.util.List;
import racingcar.domain.Car;
import racingcar.service.RaceGameService;
import racingcar.view.input.InputView;
import racingcar.view.input.dto.InputResult;
import racingcar.view.output.OutputView;

public class RaceGameController {
    private final InputView inputView;
    private final OutputView outputView;
    private final RaceGameService raceGameService;

    public RaceGameController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.raceGameService = new RaceGameService();
    }

    public void run() {
        InputResult input = inputView.readInput();

        outputView.printStartMessage();

        List<Car> cars = raceGameService.createRace(input.getCarNames());

        for (int i = 0; i < input.getTryCount(); i++) {
            raceGameService.playOneRound();
            outputView.printRoundResult(cars);
        }

        List<String> winners = raceGameService.getWinners();
        outputView.printWinners(winners);
    }
}