package racingcar.view;

import racingcar.model.Car;

import java.util.List;

public class OutputView {
    public void printHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public void printRound(List<Car> cars) {
        for (Car car : cars) {
            String statusLine = car.getName() + " : " + "-".repeat(car.getPosition());
            System.out.println(statusLine);
        }
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(",", winners));
    }

}
