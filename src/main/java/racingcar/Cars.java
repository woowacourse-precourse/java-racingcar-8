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

    public List<String> getWinners(){

        List<String> winners = new ArrayList<>();
        int max = getMaxPosition();

        for(Car car : cars){
            if(car.getPosition() == max){
                winners.add(car.getName());
            }
        }

        return winners;
    }

    private int getMaxPosition(){

        int max = -1;

        for(Car car: cars){
            if(car.getPosition() > max){
                max = car.getPosition();
            }
        }

        return max;
    }

    public List<Car> getCars(){
        return cars;
    }

}
