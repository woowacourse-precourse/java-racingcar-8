package racingcar.model;

import java.util.ArrayList;
import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

public class RacingGame {

    private final List<Car> carList;

    public RacingGame(List<String> nameCollections) {
        this.carList = new ArrayList<>();
        init(nameCollections);
    }

    public void runOneTurn() {
        for (Car car : carList) {
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            car.move(randomNumber);
        }
    }

    public List<String> finalWinnerNameReturn() {
        List<String> finalWinnerName = new ArrayList<>();
        int max = maxCountCar();

        for (Car car : carList) {
            if (car.getForwardCount() == max) {
                finalWinnerName.add(car.getName());
            }
        }
        return finalWinnerName;
    }

    public List<Car> getCarList() {
        return carList;
    }

    private void init(List<String> nameCollections) {
        for (String name : nameCollections) {
            carList.add(new Car(name));
        }
    }

    private int maxCountCar() {
        int max = 0;
        for (Car car : carList) {
            if (car.getForwardCount() > max) {
                max = car.getForwardCount();
            }
        }
        return max;
    }
}
