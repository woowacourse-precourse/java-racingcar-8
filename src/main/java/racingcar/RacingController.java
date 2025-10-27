package racingcar;

import racingcar.domain.Cars;
import racingcar.domain.RandomMoveStrategy;
import racingcar.view.InputView;
import racingcar.view.ResultView;

public class RacingController {

    public void run() {
        // 1) 입력
        String namesInput = InputView.readCarNames();   // "pobi, woni, jun"
        int tryCount = InputView.readTryCount();

        // 2) 도메인 준비 (검증은 다음 스텝에서 강화)
        Cars cars = Cars.fromCommaSeparated(namesInput);

        // 3) 경기 진행 + 라운드 출력
        ResultView.printStart();
        RandomMoveStrategy strategy = new RandomMoveStrategy();
        for (int i = 0; i < tryCount; i++) {
            cars.moveAll(strategy);
            ResultView.printRound(cars);
        }

        // 4) 우승자 출력
        ResultView.printWinners(cars.findWinnerNames());
    }
}
