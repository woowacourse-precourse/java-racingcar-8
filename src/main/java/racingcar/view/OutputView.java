package racingcar.view;

import java.util.List;
import racingcar.model.Car;

public class OutputView {

    public void printGameStart() {
        System.out.println("\n실행 결과");
    }

    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getPositionDisplay());
        }
        System.out.println(); // 라운드 구분을 위한 빈 줄
    }

    public void printWinners(List<String> winnerNames) {
        String winners = String.join(", ", winnerNames);
        System.out.println("최종 우승자 : " + winners);
    }
}
