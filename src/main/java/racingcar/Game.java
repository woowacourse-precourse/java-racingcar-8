package racingcar;

import java.util.List;
import java.util.Random;

public class Game {
    private List<Car> cars;
    private int count;
    private Random random = new Random();

    public Game(List<Car> cars, int count){
        this.cars = cars;
        this.count = count;
    }

    private void moveCars(){
        for(Car car: cars){
            car.move(random.nextInt(10));
        }
    }

    private void printPositions(){
        for(Car car: cars){
            System.out.println(car.getName() + " : " + car.getPosition());
        }
    }

    public void start(){
        System.out.println("\n실행 결과");
        for(int i=0; i<count; i++){
            moveCars();
            printPositions();
            System.out.println();
        }
    }
}
