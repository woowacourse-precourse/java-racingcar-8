package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private List<Car> carList;
    private int carCount;
    private RandomNumberGenerator randomNumberGenerator;

    private int maxDist;

    private Game(){};
    public Game(List<String> carNames, RandomNumberGenerator inputRandomNumberGeneratorImpl){
        maxDist = 0;
        carList = new ArrayList<Car>();
        randomNumberGenerator = inputRandomNumberGeneratorImpl;

        carCount = carNames.size();
        for (String newCarName: carNames) {
            var newCar = new Car(newCarName);
            carList.add(newCar);
        }
    }

    public void simulateSingleRound() {
        for (Car currentCar: carList){
            int randomNumber = randomNumberGenerator.getRandomInt();
            currentCar.goForward(randomNumber);

            maxDist = Math.max(maxDist, currentCar.getDist());
        }
    }

    public void printGameStatus() {
        for (Car currentCar: carList) {
            System.out.println(currentCar.statusString());
        }
    }

    public String getWinnerString() {
        String base = "최종 우승자 : ";

        List<String> winnerNames = new ArrayList<String>();

        for (Car currentCar: carList) {
            if (currentCar.getDist() == maxDist)
                winnerNames.add(currentCar.getName());
        }

        if (winnerNames.size() == 1)
            return base + winnerNames.getFirst();
        else
            return base + String.join(", ", winnerNames);

    }

    public List<Car> getCarList(){
        List<Car> result = new ArrayList<Car>();
        for (Car currentCar: carList) {
            result.add(currentCar.copyCar());
        }
        return result;
    }
}