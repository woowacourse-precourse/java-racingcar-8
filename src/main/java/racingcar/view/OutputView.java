package racingcar.view;

import racingcar.model.Car;

import java.util.List;

public class OutputView {
    public void printRaceStartMessage() {
        System.out.println("실행 결과");
    }

    public void printRoundResult(List<Car> carList) {
        for (Car car : carList) {
            System.out.println(car.getName() + " : " + car.getDistance());
        }
        System.out.println();
    }

    public void printFinalWinners(List<String> winnerNames) {
        String winners = String.join(", ", winnerNames);
        System.out.println("최종 우승자 : " + winners);
    }
}
