package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class MissionUtilsNumberGenerator implements NumberGenerator {

    @Override
    public int next() {
        // 0~9 범위의 정수를 반환
        return Randoms.pickNumberInRange(0, 9);
    }
}
