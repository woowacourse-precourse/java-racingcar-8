package racingcar;

import java.util.ArrayList;

public class CarFactory {

    ArrayList<Car> make (ArrayList<String> carName){
        ArrayList<Car> cars = new ArrayList<>();

        for (String car : carName) {
            Car newCar = new Car(car);
            cars.add(newCar);
        }

        return cars;
    }
}
