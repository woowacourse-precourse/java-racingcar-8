package racingcar.Model;

import racingcar.View.InputView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cars {

    private final List<Car> carList = new ArrayList<>();

    public Cars(InputView inputView){

        List<String> nameOfCars = inputView.getNameOfCars();
        for (String name : nameOfCars){
            if (name.length() > 5){
                throw new IllegalArgumentException("이름이 5자가 초과되었습니다.");
            }
        }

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
        setScoreList(scoresOfCars);

        List<String> winnerList = new ArrayList<>();
        int maxScore = Collections.max(scoresOfCars);

        for (Car car : carList){
            addWinner(maxScore, car, winnerList);
        }

        return winnerList;

    }

    public void setScoreList(List<Integer> scoresOfCars){
        for (Car car : carList){
            scoresOfCars.add(car.getScore());
        }
    }

    public void addWinner(int maxScore, Car car, List<String> winnerList){
        if (maxScore == car.getScore()){
            winnerList.add(car.getName());
        }
    }

    public boolean isAllScoreZero(){

        int isZero = 1;

        for (Car car : carList){
            if (car.getScore() == 0){
                continue;
            } else {
                isZero = 0;
            }
        }

        return isZero == 1;

    }

    public boolean isThereOnlyOneCar(){
        return carList.size() == 1;
    }

}
