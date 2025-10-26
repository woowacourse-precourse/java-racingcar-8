package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {

    public void printHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public void printRound(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        int winnerSize = winners.size();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < winnerSize; i++) {
            sb.append(winners.get(i));
            if (i < winnerSize - 1) {
                sb.append(", ");
            }
        }
        System.out.println("최종 우승자 : " + sb);
    }
}