package method;

import domain.Car.Car;

import java.util.ArrayList;
import java.util.List;

public class PrintExcutionOrder {
    
    public void printNowExcution(List<Car> carList) {
        for (Car car : carList) {
            System.out.print(car.getCarName() + " : ");
            for (int i = 0; i < car.getAdvanceCount(); i++) {
                System.out.print("-");
            }
            System.out.println();
        }
        System.out.println();
    }
    
    public PrintExcutionOrder() {
    }
}
