package racingcar.domain.generator;

import camp.nextstep.edu.missionutils.Randoms;

/**
 * 실제 게임 실행 시 사용하는 난수 제공 구현.
 * camp.nextstep.edu.missionutils.Randoms.pickNumberInRange(0, 9)를 호출한다.
 */
public class MissionNumberGenerator implements NumberGenerator {

    private static final int MIN = 0;
    private static final int MAX = 9;

    @Override
    public int next() {
        return Randoms.pickNumberInRange(MIN, MAX);
    }
}
