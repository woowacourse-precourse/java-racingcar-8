package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.view.OutputView;

import java.util.List;

/**
 * 자동차 경주 게임 클래스
 */
public final class RacingGame {

    private final List<RacingCar> racingCars;

    public RacingGame(List<String> names) {
        this.racingCars = names.stream()
                .map(RacingCar::new)
                .toList();
    }

    /**
     * 주어진 라운드 수만큼 경주 진행
     */
    public void run(final int round) {
        OutputView.printOutputGuidePrompt();

        for (int i = 0; i < round; i++) {
            move(racingCars);
            OutputView.printRacingCars(racingCars);
        }

        OutputView.printWinners(racingCars);
    }

    /**
     * 자동차들에 대해 전진 조건을 충족하면 전진
     *
     * @param racingCars
     */
    private void move(List<RacingCar> racingCars) {
        for (RacingCar racingCar : racingCars) {
            if (canMove()) {
                racingCar.move();
            }
        }
    }

    /**
     * 랜덤 숫자를 통해 전진할 수 있는지 판단
     *
     * @return
     */
    private boolean canMove() {
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }
}
