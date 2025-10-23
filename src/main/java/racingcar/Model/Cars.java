package racingcar.Model;

import racingcar.View.InputView;

import java.util.ArrayList;
import java.util.List;

public class Cars {

    private final List<Car> carList = new ArrayList<>();

    public Cars(InputView inputView){

        List<String> nameOfCars = inputView.getNameOfCars();

        for (String nameOfCar : nameOfCars) {
            Car car = new Car(nameOfCar);
            carList.add(car);
        }

    }

    public List<Car> getCarList(){
        return this.carList;
    }

}
