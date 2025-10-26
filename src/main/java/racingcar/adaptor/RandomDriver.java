package racingcar.adaptor;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.hexagon.domain.Driver;
import racingcar.hexagon.domain.Vehicle;

public class RandomDriver implements Driver {

    private static final int RANDOM_START = 0;
    private static final int RANDOM_END = 9;
    private static final int MINIUM_FOR_MOVE = 4;

    @Override
    public <T extends Vehicle<T>> T drive(T vehicle) {
        int number = Randoms.pickNumberInRange(RANDOM_START, RANDOM_END);

        if (number >= MINIUM_FOR_MOVE) {
            return vehicle.move();
        }

        return vehicle.stop();
    }
}