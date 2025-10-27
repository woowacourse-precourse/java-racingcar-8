package racingcar.service;

import racingcar.domain.Car;
import racingcar.util.RandomNumber;

import java.util.List;

import static racingcar.constant.Constant.*;

public class RoundService {
    private final RandomNumber randomNumber;

    public RoundService(RandomNumber randomNumber) {
        this.randomNumber = randomNumber;
    }

    public void moveCarsByRandom(List<Car> cars){
        for(Car car:cars){
            if(randomMoveSelect()){
                car.moveForward();
            }
        }
    }

    public Boolean randomMoveSelect(){
        int number = randomNumber.randomGenerate(START_RANDOM_NUMBER, END_RANDOM_NUMBER);
        return number >= FORWARD_CRITERIA;
    }
}
