package racingcar;

import java.util.*;

public class Cars {

    private List<Car> cars = new ArrayList<>();

    public Cars(List<String> names){
        for(String name : names) {
            cars.add(new Car(name));
        }
    }

    public void move(RandomNumber random, MoveRule move){
        for(Car car : cars){
            if(move.canMove(random.generateNumber())){
                car.move();
            }
        }
    }
}
