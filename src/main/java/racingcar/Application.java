package racingcar;

import racingcar.domain.RacingCarService;
import racingcar.presentaion.InputView;
import racingcar.presentaion.OutputView;
import racingcar.presentaion.RacingCarController;

public class Application {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        RacingCarService racingCarService = new RacingCarService();
        RacingCarController racingCarcontroller = new RacingCarController(inputView, outputView, racingCarService);

        racingCarcontroller.executeRace();
    }
}
