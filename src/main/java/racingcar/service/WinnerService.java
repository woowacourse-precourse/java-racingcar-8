package racingcar.service;

import racingcar.model.Car;

import java.util.ArrayList;
import java.util.List;

public class WinnerService {
    public List<String> whoWinner(List<Car> cars) {
        List<Car> winners = new ArrayList<>();
        int max = 0;
        for (Car car: cars) {
            if (max < car.getWinCount()) {
                max = car.getWinCount();
                if (!winners.isEmpty()) {
                    winners.clear();
                    winners.add(car);
                } else {
                    winners.add(car);
                }
            } else if (max == car.getWinCount()) {
                winners.add(car);
            }
        }
        List<String> winnerNames = new ArrayList<>();
        winners.forEach(names -> winnerNames.add(names.getName()));
        return winnerNames;
    }
}
