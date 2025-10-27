package racingcar.service.move;

import camp.nextstep.edu.missionutils.Randoms;

/*
* 랜덤 값을 기반으로 자동차의 이동 여부를 결정하는 전략 클래스
* - 0~9 사이의 난수를 생성하고, 기준값(4) 이상일 경우 이동
* */
public class RandomMoveStrategy implements MoveStrategy {
    private final int FORWARD_THRESHOLD = 4;

    @Override
    public boolean isMovable() {
        int randomValue = Randoms.pickNumberInRange(0, 9);
        return randomValue >= FORWARD_THRESHOLD;
    }
}
