package method;

import camp.nextstep.edu.missionutils.Randoms;
import domain.Car.Car;

import java.util.ArrayList;
import java.util.List;

public class RandomCarAdvance {

  private List<Car> carList = new ArrayList<>();
  private int advance;

  public void randomAdvance() {
    for(Car car : carList) {
      advance = Randoms.pickNumberInRange(0, 1);
      if(advance == 1) car.addAdvanceCount();
    }
  }

  public RandomCarAdvance(List<Car> carList) {
    this.carList = carList;
  }
}
