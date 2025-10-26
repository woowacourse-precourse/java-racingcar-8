package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumber implements NumberPick{
    @Override
    public int next() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
