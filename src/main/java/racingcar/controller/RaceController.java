package racingcar.controller;

import java.util.List;
import racingcar.dto.CarDto;
import racingcar.model.car.Cars;
import racingcar.model.input.InputSplitter;
import racingcar.model.race.RaceAnalyzer;
import racingcar.model.race.RaceProgressManager;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RaceController {
    private final InputView inputView;
    private final OutputView outputView;
    private final InputSplitter inputSplitter;
    private final RaceProgressManager raceProgressManager;
    private final RaceAnalyzer raceAnalyzer;

    public RaceController(
            InputView inputView,
            OutputView outputView,
            InputSplitter inputSplitter,
            RaceProgressManager raceProgressManager,
            RaceAnalyzer raceAnalyzer
    ) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.inputSplitter = inputSplitter;
        this.raceProgressManager = raceProgressManager;
        this.raceAnalyzer = raceAnalyzer;
    }

    public void run() {
        List<String> carNames = getCarNames();
        Cars cars = Cars.from(carNames);

        int forwardCount = getForwardCount();
        processRacing(cars, forwardCount);

        List<String> winnerNames = raceAnalyzer.getWinnerNames(cars);
        outputView.printRaceResult(winnerNames);

        inputView.close();
    }

    private List<String> getCarNames() {
        outputView.printCarNameGuide();
        String carNamesInput = inputView.readCarNames();

        return inputSplitter.splitCarNames(carNamesInput);
    }

    private int getForwardCount() {
        outputView.printForwardCountGuide();
        int forwardCount = inputView.readForwardCount();
        outputView.printEmptyLine();

        return forwardCount;
    }

    private void processRacing(Cars cars, int forwardCount) {
        outputView.printRaceProgressHeader();

        for (int i = 0; i < forwardCount; i++) {
            raceProgressManager.progress(cars);
            outputView.printRaceProgress(convertToDto(cars));
        }
    }

    private List<CarDto> convertToDto(Cars cars) {
        return cars.stream()
                .map(CarDto::from)
                .toList();
    }
}
