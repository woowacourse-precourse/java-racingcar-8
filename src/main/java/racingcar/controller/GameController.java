package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.service.RacingGameService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class GameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final RacingGameService racingGameService;

    public GameController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.racingGameService = new RacingGameService();
    }

    public void run() {
        // 1. 입력
        List<String> carNames = inputView.inputCarNames();
        int attemptCount = inputView.inputAttemptCount();

        // 2. Cars 생성
        Cars cars = createCars(carNames);

        // 3. 실행 결과 헤더 출력
        System.out.println();
        System.out.println("실행 결과");

        // 4. 시도 횟수만큼 라운드 진행
        for (int i = 0; i < attemptCount; i++) {
            racingGameService.proceedRound(cars);
            outputView.printRoundResult(cars);
        }

        // 5. 최종 우승자 출력
        List<String> winners = racingGameService.getWinners(cars);
        outputView.printWinners(winners);
    }

    private Cars createCars(List<String> names) {
        List<Car> list = new ArrayList<>();
        for (String name : names) {
            list.add(new Car(name));
        }
        return new Cars(list);
    }
}