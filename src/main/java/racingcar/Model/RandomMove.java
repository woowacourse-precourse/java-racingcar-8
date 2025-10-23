package racingcar.Model;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.View.InputView;

import java.util.List;

public class RandomMove {

    public int pickNumber(){
        return Randoms.pickNumberInRange(0, 9);
    }


}
