package racingcar.model.service;

import java.util.ArrayList;
import java.util.List;
import racingcar.model.domain.RacingCar;
import camp.nextstep.edu.missionutils.Randoms;

public class GameService {
    public List<RacingCar> initializeCars(List<String> carNames) {
        List<RacingCar> cars = new ArrayList<>();

        for (String carName : carNames) {
            cars.add(new RacingCar(carName));
        }
        return cars;
    }

    public void playRound(List<RacingCar> racingCars) {
        for (RacingCar racingCar : racingCars) {
            if (canMoveThisRound()) {
                racingCar.move();
            }
        }
    }

    private boolean canMoveThisRound() {
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }
}
