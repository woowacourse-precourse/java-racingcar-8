package racingcar;

import java.util.List;

public class Game {
    private List<Car> carList;
    private int carCount;

    private int maxDist;
    private int simulationCount;

    private Game(){};
    public Game(List<String> carNames, int simulationCountInput){
        maxDist = 0;
        simulationCount = simulationCountInput;

        carCount = carNames.size();
        for (String newCarName: carNames) {
            var newCar = new Car(newCarName);
            carList.add(newCar);
        }
    }
}
