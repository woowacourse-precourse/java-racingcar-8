package racingcar.view;

import racingcar.domain.Car;
import java.util.List;

public class OutputView {

    public void printCurrentPositions(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + repeatHyphen(car.getPosition()));
        }
        System.out.println();
    }

    private String repeatHyphen(int position) {
        return "-".repeat(position);
    }

    public void printWinners(List<String> winners) {
        String winnerNames = String.join(", ", winners);
        System.out.println("최종 우승자 : " + winnerNames);
    }
}
