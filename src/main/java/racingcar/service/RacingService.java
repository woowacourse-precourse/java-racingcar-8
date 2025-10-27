package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.model.Car;

import java.util.ArrayList;
import java.util.List;

import static java.lang.Math.max;

public class RacingService {

    public List<Car> createCars(List<String> carNames) {
        return carNames.stream()
                .map(Car::new)
                .toList();
    }

    public void playRound(List<Car> cars){
        for(Car car : cars){
            int randomNumber = Randoms.pickNumberInRange(0,9);
            car.move(randomNumber);
        }
    }

    public List<Car> getWinners(List<Car> cars){
        int maxMoves = 0;
        List<Car> winners = new ArrayList<Car>();

        for(Car car : cars){
            maxMoves = max(maxMoves,car.getMoves());
        }

        for(Car car : cars){
            if(car.getMoves() == maxMoves){
                winners.add(car);
            }
        }

        return winners;
    }
}
