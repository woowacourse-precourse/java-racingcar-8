package racingcar.view;

import racingcar.model.Car;
import racingcar.model.Cars;
import java.util.List;

public class OutputView {
    private static final String WINNER_DELIMITER = ", ";
    
    public void printRaceStart() {
        System.out.println();
        System.out.println("실행 결과");
    }
    
    public void printRoundResult(Cars cars) {
        for (Car car : cars.getCars()) {
            printCarStatus(car);
        }
        System.out.println();
    }
    
    private void printCarStatus(Car car) {
        System.out.println(car.getName() + " : " + car.getPositionDisplay());
    }
    
    public void printWinners(List<String> winners) {
        String winnerNames = String.join(WINNER_DELIMITER, winners);
        System.out.println("최종 우승자 : " + winnerNames);
    }
}