package racingcar.model.race;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomForwardDecider implements ForwardDecider {
    private final int lowerBound;
    private final int upperBound;
    private final int leastToForward;

    public RandomForwardDecider(
            int lowerBound,
            int upperBound,
            int leastToForward
    ) {
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
        this.leastToForward = leastToForward;
    }

    @Override
    public boolean shouldForward() {
        int randomValue = Randoms.pickNumberInRange(lowerBound, upperBound);

        return randomValue >= leastToForward;
    }
}
