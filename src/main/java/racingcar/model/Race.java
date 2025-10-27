package racingcar.model;

import java.util.ArrayList;
import java.util.List;

public class Race {
    private final List<Car> cars;

    public Race(List<Car> cars) {
        this.cars = cars;
    }

    public void playRound(int randomNumber) {
        for (Car car : this.cars) {
            car.moveForward(randomNumber);
        }
    }

//    public List<String> selectWinner() {
//        List<String> winners = new ArrayList<>();
//
//        int maxPosition = 0;
//        for (Car car : this.cars) {
//a
//        }
//
//        return winners;
//    }


}
