package racingcar.service.strategy;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.entity.RacingCar;

public class RandomMoveStrategy implements MoveStrategy {

    @Override
    public boolean canMove(RacingCar racingCar) {
        int randomNumber = Randoms.pickNumberInRange(0, 9);
        return randomNumber >= 4;
    }
}
