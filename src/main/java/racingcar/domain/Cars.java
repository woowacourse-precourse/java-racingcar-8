package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;


public class Cars {
    private final List<Car> cars;

    public Cars(String carNames) {
        this.cars = createCars(carNames);
    }

    private List<Car> createCars(String carNames) {
        String[] names = carNames.split(",");
        List<Car> carList = new ArrayList<>();
        for (String name : names) {
            carList.add(new Car(name.trim()));
        }
        return carList;
    }

    public void moveAll() {
        for (Car car : cars) {
            int randomNum = Randoms.pickNumberInRange(0, 9);
            car.move(randomNum);
        }
    }

    public List<String> findWinners() {
        int winnerPosition = findHighestPosition();
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == winnerPosition) {
                winners.add(car.getName());
            }
        }
        return winners;
    }

    private int findHighestPosition() {
        int highestPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > highestPosition) {
                highestPosition = car.getPosition();
            }
        }
        return highestPosition;
    }

    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }
}
