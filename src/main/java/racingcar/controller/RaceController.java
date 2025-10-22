package racingcar.controller;

import java.util.List;
import racingcar.dto.CarDto;
import racingcar.model.Cars;
import racingcar.model.ForwardDecider;
import racingcar.model.InputParser;
import racingcar.model.Racing;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RaceController {
    private final InputView inputView;
    private final OutputView outputView;
    private final InputParser inputParser;
    private final ForwardDecider forwardDecider;

    public RaceController(
            InputView inputView,
            OutputView outputView,
            InputParser inputParser,
            ForwardDecider forwardDecider
    ) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.inputParser = inputParser;
        this.forwardDecider = forwardDecider;
    }

    public void run() {
        Racing racing = createRacing();

        progressRacing(racing);

        outputView.printRaceResult(racing.getWinnerNames());
    }

    private Racing createRacing() {
        List<String> carNames = getCarNames();
        Cars cars = new Cars(carNames);

        return new Racing(forwardDecider, cars);
    }

    private void progressRacing(Racing racing) {
        int forwardCount = getForwardCount();

        outputView.printRaceProgressHeader();
        for (int i = 0; i < forwardCount; i++) {
            racing.progressRace();
            List<CarDto> currentResult = racing.getCurrentResult();

            outputView.printRaceProgress(currentResult);
        }
    }

    private List<String> getCarNames() {
        outputView.printCarNameGuide();
        String carNamesInput = inputView.readCarNames();

        return inputParser.parseCarNames(carNamesInput);
    }

    private int getForwardCount() {
        outputView.printForwardCountGuide();
        int forwardCount = inputView.readForwardCount();
        outputView.printEmptyLine();

        return forwardCount;
    }
}
