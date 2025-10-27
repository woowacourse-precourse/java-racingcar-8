package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Stadium;

import java.util.List;

public class OutputView {
    public void process() {
        Stadium stadium = Stadium.getInstance();
        List<Car> cars = stadium.getCars();

        System.out.println("\n실행 결과");

        for(int i=0; i<stadium.getTryCount(); i++) {
            for(Car car : cars) {
                System.out.println(car.getCarName() + " : " + "-".repeat(car.getRecords(i)));
            }
            System.out.print("\n");
        }
    }

    public void finalWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
