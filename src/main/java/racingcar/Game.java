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


}
