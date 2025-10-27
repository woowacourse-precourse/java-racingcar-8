package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class MoveWay {

    public boolean validation(){
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }
}
