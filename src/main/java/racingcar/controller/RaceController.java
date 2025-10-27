package racingcar.controller;

import racingcar.model.Car;
import racingcar.service.RaceService;
import racingcar.util.ValidatorUtils;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

import static racingcar.util.ValidatorUtils.validateTotalRounds;

public class RaceController {
    private final InputView inputView;
    private final OutputView outputView;
    private final RaceService raceService;

    public RaceController(InputView inputView, OutputView outputView, RaceService raceService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.raceService = raceService;
    }

    public void run() {
        String carNames = inputView.getCarNames();
        String roundInput = inputView.getCount();
        validateTotalRounds(roundInput);

        int totalRounds = Integer.parseInt(roundInput);
        raceService.createCars(carNames);

        outputView.printRaceStartMessage();
        for(int i=0; i<totalRounds; i++){
            List<Car> currentStatus = raceService.moveOneRound();
            outputView.printRoundResult(currentStatus);
        }

        List<String> winnerNames = raceService.selectWinners();
        outputView.printFinalWinners(winnerNames);
    }
}
