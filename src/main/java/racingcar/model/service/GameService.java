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

    public List<RacingCar> getWinner(List<RacingCar> racingCars) {
        List<RacingCar> winner = new ArrayList<>();

        int maxDistance = -1;
        for (RacingCar racingCar : racingCars) {
            maxDistance = Math.max(maxDistance, racingCar.getDistance());
        }

        for (RacingCar racingCar : racingCars) {
            if (racingCar.getDistance() == maxDistance) {
                winner.add(racingCar);
            }
        }
        return winner;
    }
}
