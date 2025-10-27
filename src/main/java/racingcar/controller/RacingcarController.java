package racingcar.controller;

import racingcar.model.Car;
import racingcar.model.Record;
import racingcar.service.CarService;
import racingcar.service.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

/**
 * 사용자 입력을 받아 경주를 진행하고 결과를 출력하는 컨트롤러이다.
 */
public class RacingcarController {

    private final CarService carService;
    private final RacingService racingService;
    private final InputView inputView;
    private final OutputView outputView;

    /**
     * 컨트롤러를 초기화한다.
     *
     * @param carService    자동차 관련 비즈니스 로직
     * @param racingService 경주 진행 로직
     * @param inputView     사용자 입력 뷰
     * @param outputView    결과 출력 뷰
     */
    public RacingcarController(CarService carService, RacingService racingService, InputView inputView, OutputView outputView) {
        this.carService = carService;
        this.racingService = racingService;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    /**
     * 레이싱카 게임의 전체 흐름을 실행한다.
     */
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
