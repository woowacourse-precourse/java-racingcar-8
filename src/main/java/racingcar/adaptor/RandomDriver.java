package racingcar.adaptor;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.hexagon.domain.Driver;
import racingcar.hexagon.domain.Vehicle;

public class RandomDriver implements Driver {

    @Override
    public void drive(Vehicle vehicle) {
        int number = Randoms.pickNumberInRange(0, 9);

        if (number >= 4) {
            vehicle.move();
            return;
        }

        vehicle.stop();
    }
}