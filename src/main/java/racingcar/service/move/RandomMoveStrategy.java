package racingcar.service.move;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveStrategy implements MoveStrategy {
    private final int FORWARD_THRESHOLD = 4;

    @Override
    public boolean isMovable() {
        int randomValue = Randoms.pickNumberInRange(0, 9);
        return randomValue >= FORWARD_THRESHOLD;
    }
}
