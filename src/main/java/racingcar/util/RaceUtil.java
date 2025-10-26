package racingcar.util;

import camp.nextstep.edu.missionutils.Randoms;

public class RaceUtil {

    // 주사위 굴리기
    public static int randomDice() {
        return Randoms.pickNumberInRange(0, 9);
    }

    // 문자 -> 숫자
    public static int changeStringToNumber(String rab) {
        try {
            return Integer.parseInt(rab);
        } catch (Exception e) {
            throw new IllegalArgumentException("숫자가 아니거나 숫자가 너무 큽니다.");
        }
    }

}
