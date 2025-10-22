package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomForwardDecider implements ForwardDecider {
    private static final int LOWER_BOUND = 0;
    private static final int UPPER_BOUND = 9;
    private static final int LEAST_TO_FORWARD = 4;

    @Override
    public boolean shouldForward() {
        int randomValue = Randoms.pickNumberInRange(LOWER_BOUND, UPPER_BOUND);

        return randomValue >= LEAST_TO_FORWARD;
    }
}
