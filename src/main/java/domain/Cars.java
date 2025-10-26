package domain;

import java.util.ArrayList;
import java.util.List;

public class Cars {

    private List<Car> carList = new ArrayList<>();
    private final MoveStartegy moveStartegy;
    public Cars(String[] carNames, MoveStartegy moveStartegy) {
        for (String name : carNames) {
            carList.add(new Car(name));
        }
        this.moveStartegy = moveStartegy;
    }

    public List<Car> getCarList(){
        return this.carList;
    }
    public void moveForward() {
        for (Car car : carList) {
            car.forward(moveStartegy);
        }
    }

    public void printCarState() {
        for (Car car : carList) {
            System.out.println(car.toString());
        }
        System.out.println();
    }
}
