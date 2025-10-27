package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomStrategy implements MoveStrategy{

    @Override
    public boolean validationMove(){
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }
}
