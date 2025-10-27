package racingcar.Model;

import racingcar.View.InputView;

import java.util.*;

public class Cars {

    private final List<Car> carList = new ArrayList<>();

    public Cars(List<String> nameList){

        doExceptionHandling(nameList);

        for (String nameOfCar : nameList) {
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
            if (car.getScore() != 0) {
                isZero = 0;
                break;
            }
        }

        return isZero == 1;

    }

    private void doExceptionHandling(List<String> nameList){
        isThereOnlyOneCar(nameList);
        isValidName(nameList);
        checkSameName(nameList);
    }

    private void isThereOnlyOneCar(List<String> nameList){
        if (nameList.size() == 1){
            throw new IllegalArgumentException("출전 자동차가 2대 이상이어야 경주가 가능합니다.");
        }
    }

    private void isValidName(List<String> nameOfCars){
        for (String name : nameOfCars){
            if (name.isBlank()){
                throw new IllegalArgumentException("자동차 이름이 제대로 입력되지 않았습니다.");
            } else if (name.contains(" ")){
                throw new IllegalArgumentException("자동차 이름에 공백이 있습니다.");
            } else if (name.length() > 5){
                throw new IllegalArgumentException("자동차 이름이 5자가 초과되었습니다.");
            }
        }
    }

    private void checkSameName(List<String> nameOfCars){
        Set<String> nameSet = new HashSet<>(nameOfCars);
        if (nameSet.size() != nameOfCars.size()){
            throw new IllegalArgumentException("중복된 자동차 이름이 있습니다.");
        }
    }

}
