package racingcar.controller;

import java.util.List;
import java.util.Map;
import racingcar.model.RaceService;
import racingcar.model.RacingCar;
import racingcar.model.RacingCars;
import racingcar.util.Parser;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RaceController {
    private final InputView inputView;
    private final OutputView outputView;
    private RaceService raceService;

    public RaceController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        String carNames = inputView.readCarNames();
        String tryCount = inputView.readTryCount();

        RacingCars racingCars = RacingCars.from(Parser.splitByComma(carNames));
        raceService = new RaceService(Parser.parseToInteger(tryCount), racingCars);

        Map<Integer, String> roundResult = raceService.startRace();
        List<String> winner = racingCars.findWinner();

        outputView.roundResultPrint(roundResult);
        outputView.finalWinner(winner);
    }
}
