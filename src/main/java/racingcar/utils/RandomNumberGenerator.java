package racingcar.utils;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomNumberGenerator {

    private static final int MOVE_STANDARD = 4;

    public static boolean canMove(){
        int randomValue = Randoms.pickNumberInRange(0, 9);
        return randomValue >= MOVE_STANDARD;

    }
}
