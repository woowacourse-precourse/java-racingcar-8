package racingcar.Model;

import racingcar.View.InputView;

import java.util.ArrayList;
import java.util.Collections;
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

    public List<String> getWinnerList(){

        List<Integer> scoresOfCars = new ArrayList<>();

        for (Car car : carList){
            scoresOfCars.add(car.getScore());
        }

        int maxScore = Collections.max(scoresOfCars);

        List<String> winnerList = new ArrayList<>();

        for (Car car : carList){
            if (maxScore == car.getScore()){
                winnerList.add(car.getName());
            }
        }

        return winnerList;

    }

}
