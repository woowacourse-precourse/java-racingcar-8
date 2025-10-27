package racingcar.application;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Cars;
import racingcar.domain.strategy.MoveStrategy;
import racingcar.view.OutputView;

import java.util.function.IntSupplier;

public class RacingGame {

    private final IntSupplier numberSupplier;

    /** 기본 생성자: 기존 동작 그대로 (0~9 난수) */
    public RacingGame() {
        this(() -> Randoms.pickNumberInRange(0, 9));
    }

    /** 테스트 친화적 생성자: 번호 공급자를 주입 가능 */
    public RacingGame(IntSupplier numberSupplier) {
        this.numberSupplier = numberSupplier;
    }

    public void play(Cars cars, int attempts, MoveStrategy strategy) {
        for (int i = 0; i < attempts; i++) {
            cars.moveAll(strategy, numberSupplier);
            OutputView.printRound(cars);
        }
    }
}
