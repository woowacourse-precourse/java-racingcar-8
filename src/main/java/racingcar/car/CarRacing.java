package racingcar.car;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;

public class CarRacing {
    private final List<Car> carList;

    public CarRacing(List<Car> carList) {
        this.carList = carList;
    }

    public static CarRacing of(List<Car> carList) {
        return new CarRacing(carList);
    }

    public void race() {
        for(Car car : carList) {
            int forwardCount = Randoms.pickNumberInRange(0, 9);
            if (forwardCount >= 4) car.forward(forwardCount);
            car.printLastRace(forwardCount);
        }

    }

    public List<Car> getWinners() {
        int max = getMaxCarForward();
        List<Car> winners = findWinners(max);
        return winners;
    }

    private List<Car> findWinners(int target) {
        return Collections.singletonList(carList.stream()
                .filter(car -> car.getForwardCount() == target)
                .findAny()
                .orElse(null));
    }

    private int getMaxCarForward() {
        return carList.stream()
                .mapToInt(Car::getForwardCount)
                .max()
                .orElse(0);
    }
}
