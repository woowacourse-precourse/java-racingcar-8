package racingcar;
import camp.nextstep.edu.missionutils.Randoms;
public class Car {
  private String name;
  private int forwardCount;

  public Car(String name) {
    this.name = name;
  }

  public void run(int number){
    if (number >= 4){
      forwardCount ++;
    }
  }

  public int getForwardCount() {
    return forwardCount;
  }
}
