package racingcar.view;

import java.util.ArrayList;
import java.util.List;
import racingcar.model.Car;

public class ResultFormatter {

  public static final String FINAL_WINNER = "최종 우승자 : ";
  public static final String DELIMITER = " : ";
  public static final String FORWARD_SYMBOL = "-";

  public String currentState(Car car) {
    StringBuilder sb = new StringBuilder();
    sb.append(car.getName()).append(DELIMITER);
    for (int i = 0; i < car.getForwardCount(); i++) {
      sb.append(FORWARD_SYMBOL);
    }
    return sb.toString();
  }

  private int maxCountCar(List<Car> carList) {
    int max = 0;
    for (Car car : carList) {
      if (car.getForwardCount() > max) {
        max = car.getForwardCount();
      }
    }
    return max;
  }

  private List<String> finalWinnerNameReturn(List<Car> carList) {
    List<String> finalWinnerName = new ArrayList<>();
    int max = maxCountCar(carList);

    for (Car car : carList) {
      if (car.getForwardCount() == max) {
        finalWinnerName.add(car.getName());
      }
    }
    return finalWinnerName;
  }

  public String getFinalWinner(List<Car> carList) {
    List<String> finalWinnerName = finalWinnerNameReturn(carList);
    String name = String.join(", ", finalWinnerName);
    return FINAL_WINNER + name;
  }

}
