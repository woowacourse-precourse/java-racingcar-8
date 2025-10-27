package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class Engine {

    private static final Integer MINIMUM_NUMBER_IN_RANGE = 0;
    private static final Integer MINIMUM_NUMBER_FOR_IGNITION = 4;
    private static final Integer MAXIMUM_NUMBER_IN_RANGE = 9;

    public Engine() {
    }

    public boolean checkIgnitionConditionIsMeet() {
        int generatedNumberForIgnition = generateRandomNumber();
        return generatedNumberForIgnition >= MINIMUM_NUMBER_FOR_IGNITION;
    }

    protected int generateRandomNumber() {
        return Randoms.pickNumberInRange(MINIMUM_NUMBER_IN_RANGE, MAXIMUM_NUMBER_IN_RANGE);
    }
}
