package racingcar.Service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.Domain.RacingCar;

public class CarService {
    public int getRandomNumber(){
        return Randoms.pickNumberInRange(0, 9);
    }
}
