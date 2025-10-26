package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class RacingGame {
    private static final int MOVE_THRESHOLD = 4;
    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;

    public void playOneRound(Cars cars) {
        for (Car car : cars.asList()) {
            int n = Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
            if (canMove(n)) {
                car.move();
            }
        }
    }

    // 테스트 용이성을 위해 별도 분리
    public boolean canMove(int n) {
        return n >= MOVE_THRESHOLD;
    }
}