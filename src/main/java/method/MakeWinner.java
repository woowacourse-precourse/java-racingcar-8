package method;

import domain.Car.Car;

import java.util.ArrayList;
import java.util.List;

public class MakeWinner {

  private final List<String> winnerList = new ArrayList<>();

  public MakeWinner() {
  }

  public void MakeWinnerList(List<Car> carList) {
    for(Car car : carList) {
      int max = -9;
      if(max < car.getAdvanceCount()) {
        winnerList.clear();
        winnerList.add(car.getCarName());
        max = car.getAdvanceCount();
      }
      else if(max == car.getAdvanceCount()) {
        winnerList.add(car.getCarName());
      }
    }
  }

  public List<String> getWinnerList() {
    return winnerList;
  }
}
