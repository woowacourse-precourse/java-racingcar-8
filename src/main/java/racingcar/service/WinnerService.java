package racingcar.service;

import racingcar.model.Car;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

/*
* 우승자를 계산하고 출력하는 서비스 클래스
* - 최대 이동 거리를 계산하고, 동일 거리의 자동차를 모두 우승자로 뽑음
* */
public class WinnerService {
    private final OutputView outputView;

    public WinnerService() {
        this.outputView = new OutputView();
    }

    public void printWinners(List<Car> cars) {
        int maxPosition = findMaxPosition(cars);
        List<String> winners = extractWinnerNames(cars, maxPosition);
        outputView.printWinners(winners);
    }

    private int findMaxPosition(List<Car> cars) {
        int max = 0;

        for (Car car : cars) {
            if (car.getPosition() > max) {
                max = car.getPosition();
            }
        }

        return max;
    }

    private List<String> extractWinnerNames(List<Car> cars, int maxPosition) {
        List<String> winners = new ArrayList<>();

        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }

        return winners;
    }
}
