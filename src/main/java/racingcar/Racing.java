package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Racing {
    public static int step() {
        if (Randoms.pickNumberInRange(0,9)>= 4){
            return 1;
        }
        else {
            return 0;
        }

    }
}