package racingcar.domain;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

public class RandomNumberFactory {
    public static Integer createRandomNumber() {
        return pickNumberInRange(0, 9);
    }
}
