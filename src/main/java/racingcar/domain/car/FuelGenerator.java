package racingcar.domain.car;

import camp.nextstep.edu.missionutils.Randoms;

public class FuelGenerator {

    public int generateFuel() {
        return Randoms.pickNumberInRange(0, 9);
    }

}
