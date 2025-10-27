package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberGeneratorImpl implements RandomNumberGenerator{
    @Override
    public int getRandomInt() {
        return Randoms.pickNumberInRange(0,9);
    }
}
