package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class MoveOrNot {

    // 전진 기준과 랜덤값 생성 범위
    private static final int FORWARD_THRESHOLD = 4;
    private static final int START_RANGE = 0;
    private static final int END_RANGE = 9;


    public boolean isMovable() {
        int randomNumber = generateRandomNumber();
        return randomNumber >= FORWARD_THRESHOLD;
    }

    private int generateRandomNumber() {
        return Randoms.pickNumberInRange(START_RANGE, END_RANGE);
    }
}