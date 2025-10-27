package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private static final int MOVABLE_NUMBER_STANDARD = 4;
    private static final int NAME_LENGTH_STANDARD = 5;
    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;

    public List<Car> makeCars(List<String> carNames){
        validateNamesLength(carNames);
        Cars cars = new Cars(carNames);
        return cars.getCarRepository();
    }

    private void validateNamesLength(List<String> carNames) {
        for (String name : carNames) {
            validateNameLength(name);
        }
    }

    private void validateNameLength(String name) {
        if (name.length() > NAME_LENGTH_STANDARD) {
            throw new IllegalArgumentException("[ERROR] 자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    public void run(int tryCount, List<Car> cars){
        for(int i=0;i<tryCount;i++){
            runOneRound(cars);
        }
    }

    private void runOneRound(List<Car> cars){
        for(Car car : cars){
            boolean isMovable = isMovable(makeRandomNumber());
            if(isMovable){
                car.moveForward();
            }
        }
    }

    private boolean isMovable(int randomNumber) {
        if (randomNumber >= MOVABLE_NUMBER_STANDARD) {
            return true;
        }
        return false;
    }

    private int makeRandomNumber() {
        return Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
    }

    public List<String> findWinners(List<Car> cars){
        List<String> winnerNames = new ArrayList<>();
        int maxPosition =0;
        for(Car car: cars){
            updateWinner(winnerNames, maxPosition, car);
        }
        return winnerNames;
    }

    private List<String> updateWinner(List<String> winnerNames, int maxPosition, Car car){
        if(car.getPosition()==maxPosition){
            winnerNames.add(car.getName());
        }
        else if(car.getPosition()>maxPosition){
            winnerNames.clear();
            winnerNames.add(car.getName());
        }
    }
}
