package racingcar.domain.car;

import camp.nextstep.edu.missionutils.Randoms;

public class FuelGenerator {

    private static final int FUEL_MINIMUM_VALUE = 0;
    private static final int FUEL_MAXIMUM_VALUE = 9;

    public int generateFuel() {
        return Randoms.pickNumberInRange(FUEL_MINIMUM_VALUE, FUEL_MAXIMUM_VALUE);
    }

}
