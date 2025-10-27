package racingcar;

import java.util.List;

public class OutputView {

    public void printRound(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(formatRound(car));
        }
        System.out.println();
    }

    public String formatRound(Car car) {
        return car.name + " : " + "-".repeat(car.pos);
    }

    public void printWinners(List<String> winners) {
        System.out.println(formatWinners(winners));
    }

    public String formatWinners(List<String> winners) {
        String winner = String.join(", ", winners);
        return "최종 우승자 : " + winner;
    }

}
