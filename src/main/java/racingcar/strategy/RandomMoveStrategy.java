package racingcar.strategy;

import camp.nextstep.edu.missionutils.Randoms;

// 실제 난수를 생성하는 이동 전략 구현체 (프로덕션용)
public class RandomMoveStrategy implements MoveStrategy {
    private static final int MIN_RANDOM_VALUE = 0;
    private static final int MAX_RANDOM_VALUE = 9;

    // 0~9 사이의 랜덤 숫자를 생성
    @Override
    public int generateRandomNumber() {
        return Randoms.pickNumberInRange(MIN_RANDOM_VALUE, MAX_RANDOM_VALUE);
    }
}

