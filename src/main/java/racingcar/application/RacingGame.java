package racingcar.application;

import racingcar.domain.Cars;
import racingcar.domain.strategy.MoveStrategy;
import racingcar.view.OutputView;

public class RacingGame {

    /**
     * attempts 회수만큼 라운드를 진행한다.
     * 각 라운드에서 모든 자동차를 이동시키고, 라운드 결과를 출력한다.
     */
    public void play(Cars cars, int attempts, MoveStrategy strategy) {
        for (int i = 0; i < attempts; i++) {
            cars.moveAll(strategy, () -> camp.nextstep.edu.missionutils.Randoms.pickNumberInRange(0, 9));
            OutputView.printRound(cars);
        }
    }
}
