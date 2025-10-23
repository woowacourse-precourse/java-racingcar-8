package method;

import camp.nextstep.edu.missionutils.Randoms;
import domain.Car.Car;

public class RandomCarAdvance {

  private Car car;
  private int advance;

  public void randomAdvance() {
    advance = Randoms.pickNumberInRange(0, 1);
    if(advance == 1) car.addAdvanceCount();
  }

  public RandomCarAdvance(Car car) {
    this.car = car;
  }
}
