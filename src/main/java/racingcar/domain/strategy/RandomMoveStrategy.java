package racingcar.domain.strategy;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveStrategy implements MoveStrategy {
    @Override
    public boolean movable(int number) {  // 인자를 받아 판정만 함
        return number >= 4;
    }
}