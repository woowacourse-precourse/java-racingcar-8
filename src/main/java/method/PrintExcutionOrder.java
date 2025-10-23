package method;

import domain.Car.Car;

import java.util.ArrayList;
import java.util.List;

public class PrintExcutionOrder {
  List<Car> carList = new ArrayList<>();

  public void printNowExcution() {
    for(Car car : carList) {
      System.out.print(car.getCarName() + " : ");
      for(int i = 0; i < car.getAdvanceCount(); i++) {
        System.out.print("-");
      }
      System.out.println();
    }
    System.out.println();
  }

  public PrintExcutionOrder(List<Car> carList) {
    this.carList = carList;
  }
}
