package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class RacingCarService {

    private boolean shouldCarMoveForward() {
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }
}
