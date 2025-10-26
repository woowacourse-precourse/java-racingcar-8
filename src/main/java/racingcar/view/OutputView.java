package racingcar.view;

import racingcar.model.Car;

import java.util.List;

public class OutputView {

    public void printExecutionHeader() {
        System.out.println("\n실행 결과");
    }

    public void printWinnerHeader() {
        System.out.print("\n최종 우승자 : ");
    }

    private void printSingleCarExecution(Car car) {
        System.out.printf("%s : %s\n", car.getName(), "-".repeat(car.getDistance()));
    }

    public void printExecutionResults(List<Car> cars) {
        cars.forEach(this::printSingleCarExecution);
        System.out.println();
    }

    public void printWinner(List<String> winners) {
        String winnerString = String.join(", ", winners);
        System.out.print(winnerString);
    }
}
