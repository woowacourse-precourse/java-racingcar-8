package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private List<Car> carList;
    private int carCount;

    private int maxDist;

    private Game(){};
    public Game(List<String> carNames){
        maxDist = 0;
        carList = new ArrayList<Car>();

        carCount = carNames.size();
        for (String newCarName: carNames) {
            var newCar = new Car(newCarName);
            carList.add(newCar);
        }
    }

    public void simulateSingleRound() {
        for (Car currentCar: carList){
            int randomNumber = Randoms.pickNumberInRange(0,9);
            currentCar.goForward(randomNumber);

            maxDist = Math.max(maxDist, currentCar.getDist());
        }
    }

    public void printGameStatus() {
        for (Car currentCar: carList) {
            System.out.println(currentCar.statusString());
        }
    }
}
