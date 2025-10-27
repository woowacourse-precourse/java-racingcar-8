package racingcar.presentaion;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.RacingCarService;
import racingcar.domain.RacingResult;
import racingcar.utils.CarFactory;
import racingcar.utils.InputPreProcessor;

public class RacingCarController {
    private final InputView inputView;
    private final OutputView outputView;
    private final RacingCarService racingCarService;

    public RacingCarController(InputView inputView, OutputView outputView, RacingCarService racingCarService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.racingCarService = racingCarService;
    }

    public void executeRace() {
        String[] carNames = InputPreProcessor.processCarNames(inputView.readCarNames());
        int tryCount = InputPreProcessor.processTryCount(inputView.readTryCount());

        RacingResult result = racingCarService.startRace(CarFactory.makeCars(carNames), tryCount);

        outputView.printDefaultMessage();
        outputView.printRoundsResult(result.getRacingRoundsResult());
        outputView.printWinners(result.getWinners());

        Console.close();
    }
}
