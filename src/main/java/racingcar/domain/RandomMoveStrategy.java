package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveStrategy implements MoveStrategy {
    @Override
    public boolean movable() {
        // 0~9에서 4 이상이면 전진
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }
}
