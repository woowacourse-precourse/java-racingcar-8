package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;

public class OutputView {
    public void printStartRaceMessage() {
        System.out.println("\n실행 결과");
    }


    public void printOnceRaceGameResult(Cars cars) {
        for (Car car : cars.getCars()) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    public void printRaceGameWinners(List<String> raceWinners) {
        System.out.println("최종 우승자 : " + String.join(", ", raceWinners));
    }
}
