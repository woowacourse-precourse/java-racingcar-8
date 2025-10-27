package racingcar;

import racingcar.controller.RacingcarController;
import racingcar.service.CarService;
import racingcar.service.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

/**
 * 애플리케이션을 구동하기 위한 진입점을 제공한다.
 */
public class Application {

    /**
     * 레이싱카 게임을 실행한다.
     *
     * @param args 실행 인자 (사용 안함)
     */
    public static void main(String[] args) {
        RacingcarController racingcarController = new RacingcarController(
                new CarService(),
                new RacingService(),
                new InputView(),
                new OutputView()
        );
        racingcarController.run();
    }
}
