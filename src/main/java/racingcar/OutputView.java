package racingcar;

import java.util.List;

public class OutputView {

    public void printResultTitle() {
        System.out.println("\n실행 결과");
    }

    public void printRoundResult(Cars cars) {
        List<Car> carList = cars.getCars();
        for (int i = 0; i < carList.size(); i++) {
            Car car = carList.get(i);
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
