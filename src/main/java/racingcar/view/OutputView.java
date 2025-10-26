package racingcar.view;

import java.util.List;
import racingcar.model.Car;

public class OutputView {
    public static final String FINAL_WINNER = "최종 우승자 : ";
    public static final String DELIMITER = " : ";
    public static final String FORWARD_SYMBOL = "-";


    public void printRaceStatus(List<Car> carList) {
        for (Car car : carList) {
            String currentState = formatCarStatus(car);
            System.out.println(currentState);
        }
        System.out.println();
    }

    public void printFinalWinners(List<String> finalWinnerName) {
        String finalWinner = String.join(", ", finalWinnerName);
        System.out.println(FINAL_WINNER + finalWinner);
    }

    //캡슐화
    private String formatCarStatus(Car car) {
        StringBuilder sb = new StringBuilder();
        sb.append(car.getName()).append(DELIMITER);
        for (int i = 0; i < car.getForwardCount(); i++) {
            sb.append(FORWARD_SYMBOL);
        }
        return sb.toString();
    }
}
