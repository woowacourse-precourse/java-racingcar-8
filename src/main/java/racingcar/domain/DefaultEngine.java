package racingcar.domain;


import camp.nextstep.edu.missionutils.Randoms;

public class DefaultEngine implements Engine {
    @Override
    public int run() {
        if (Randoms.pickNumberInRange(0, 9) >= 4)
            return 1;
        return 0;
    }
}
