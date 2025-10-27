package racingcar.util;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberGenerator implements RandomNumberGeneratorInterface {

    @Override
    public int generate() {
        // 실제 미션 라이브러리를 사용하여 난수 생성
        return Randoms.pickNumberInRange(0, 9);
    }
}
