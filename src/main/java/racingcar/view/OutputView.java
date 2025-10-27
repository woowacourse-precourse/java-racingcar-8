package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {
    public void printRoundResult(List<Car> cars, int round) {
        if (round == 1) {
            System.out.println("실행 결과");
        }

        cars.forEach(this::printCarTrace);
        System.out.println();
    }

    private void printCarTrace(Car car) {
        System.out.print(car.getName() + " : ");
        for (int i = 0; i < car.getPosition(); i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        System.out.print("최종 우승자 : ");
        for (int i = 0; i < winners.size() - 1; i++) {
            System.out.print(winners.removeFirst() + ", ");
        }
        System.out.print(winners.removeFirst());
    }
}
