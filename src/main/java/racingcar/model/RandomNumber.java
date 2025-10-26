package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

/**
 * 랜덤 숫자 추출을 위한 클래스입니다.
 */
public class RandomNumber implements NumberGenerator {
    public int pickNumber() {
        return Randoms.pickNumberInRange(0, 9);
    }
}