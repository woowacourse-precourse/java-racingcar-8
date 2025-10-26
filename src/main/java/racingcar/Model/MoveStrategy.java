package racingcar.Model;

import camp.nextstep.edu.missionutils.Randoms;

public class MoveStrategy {
    public boolean canMove() {
        int randomNumber = Randoms.pickNumberInRange(0, 9);
        return randomNumber >= 4;
    }
}
