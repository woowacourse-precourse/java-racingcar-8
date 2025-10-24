package racingcar.Model;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMove {

    public int pickNumber(){
        return Randoms.pickNumberInRange(0, 9);
    }


}
