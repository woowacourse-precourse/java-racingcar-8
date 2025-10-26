package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.utils.CarFactory;

public class RacingCarService {

    public void startRace(String[] carNames, int tryCount) {

        Car[] cars = CarFactory.makeCars(carNames);

        for (int i = 0; i < tryCount; i++) {
            runSingleRound(cars);
            printCurrentPositions(cars);
        }
    }

    private void runSingleRound(Car[] cars) {
        for (Car car : cars) {
            if (shouldCarMoveForward()){
                car.moveForward();
            }
        }
    }

    private boolean shouldCarMoveForward() {
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }

    private void printCurrentPositions(Car[] cars) {
        for (Car car : cars) {
            System.out.print(car.getName() + " : ");
            for (int j=0 ; j < car.getCurrentPosition() ; j++) {
                System.out.print("-");
            }
            System.out.println();
        }
        System.out.println();
    }
}
