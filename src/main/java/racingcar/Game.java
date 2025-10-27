package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private List<Car> cars;
    int maxNumber = 0;

    public Game(List<Car> cars){
        this.cars = cars;
    }

    private void moveCars(){
        for(Car car: cars){
            car.move(Randoms.pickNumberInRange(0, 9));
        }
    }

    private void printPositions(){
        for(Car car: cars){
            System.out.println(car.getName() + " : " + car.getPositionString());
        }
    }

    public void start(int count){
        System.out.println("\n실행 결과");
        for(int i=0; i<count; i++){
            moveCars();
            printPositions();
            System.out.println();
        }
    }

    public void end(){
        for(Car car: cars){
            maxNumber = Math.max(maxNumber, car.getPosition());
        }

        List<String> winners = new ArrayList<>();
        for(Car car: cars){
            if(car.getPosition() == maxNumber){
                winners.add(car.getName());
            }
        }

        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
