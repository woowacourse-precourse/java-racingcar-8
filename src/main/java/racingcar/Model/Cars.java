package racingcar.Model;

import racingcar.View.InputView;

import java.util.ArrayList;
import java.util.List;

public class Cars {

    private List<Car> carList = new ArrayList<>();
    private final InputView inputView = new InputView();

    public Cars(){

        List<String> nameOfCars = inputView.getNameOfCars();

        for (String nameOfCar : nameOfCars) {
            Car car = new Car(nameOfCar);
            carList.add(car);
        }

    }

    public void introduce(){

        for (Car car : carList){
            car.introduce();
        }

    }

}
