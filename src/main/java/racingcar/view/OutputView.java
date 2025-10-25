package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.RoundSnapshot;
import racingcar.domain.CarSnapshot;

import java.util.List;

public class OutputView {

    public void printResultHeader() {
        System.out.println("실행 결과");
    }

    public void printRound(RoundSnapshot snapshot) {
        for (CarSnapshot car : snapshot.getCars()) {
            System.out.println(car.name() + " : " + "-".repeat(car.position()));
        }
        System.out.println();
    }

    public void printWinners(List<Car> winners) {
        String winnerNames = String.join(", ",
                winners.stream()
                        .map(Car::getName)
                        .toList());
        System.out.println("최종 우승자 : " + winnerNames);
    }

}
