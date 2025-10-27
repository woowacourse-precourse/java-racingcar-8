package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class RacingService {
    private static final int START_NUMBER = 0;
    private static final int END_NUMBER = 9;
    private static final int THRESHOLD = 4;

    private boolean shouldMove() {
        int randomNumber = Randoms.pickNumberInRange(START_NUMBER, END_NUMBER);
        return randomNumber >= THRESHOLD;
    }

    public void playRound(int[] status) {
        for (int i = 0; i < status.length; i++) {
            if (shouldMove()) {
                status[i] = status[i] + 1;
            }
        }
    }

}
