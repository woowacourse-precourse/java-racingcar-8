package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import racingcar.app.GameRunner;
import racingcar.domain.ThresholdMovePolicy;

public class Application {
    public static void main(String[] args) {

            GameRunner runner = new GameRunner(
                    new ThresholdMovePolicy(4)
            );
            runner.run();
    }
}
