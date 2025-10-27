package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.view.OutputView;

import java.util.List;

/**
 * 자동차 경주 게임 클래스
 */
public final class RacingGame {

    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;
    private static final int MOVE_THRESHOLD = 4;

    private final RacingCars racingCars;
    private final OutputView outputView;

    public RacingGame(List<String> names, OutputView outputView) {
        this.racingCars = new RacingCars(names);
        this.outputView = outputView;
    }

    /**
     * 주어진 라운드 수만큼 경주 진행
     */
    public void run(final int round) {
        outputView.printOutputGuidePrompt();

        for (int i = 0; i < round; i++) {
            racingCars.move(() -> Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX) >= MOVE_THRESHOLD);

            outputView.printRacingCars(racingCars.snapshot());
        }

        outputView.printWinners(racingCars.getWinners());
    }
}
