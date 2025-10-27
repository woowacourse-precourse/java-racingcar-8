package racingcar;

import java.util.List;

public class OutputView {

    public void printResultHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            printCarStatus(car);
        }
        System.out.println();
    }

    private void printCarStatus(Car car) {
        System.out.println(car.getName() + " : " + generatePositionBar(car.getPosition()));
    }

    private String generatePositionBar(int position) {
        return "-".repeat(position);
    }

    public void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
