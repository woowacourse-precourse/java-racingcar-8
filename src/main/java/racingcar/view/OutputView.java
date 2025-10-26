package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

public class OutputView {

    public void printProcess(List<Car> cars){
        for(Car car : cars){
            System.out.println(car.getName() + " : " + "-".repeat(car.getPostion()));
        }
        System.out.println();
    }

    public void printWinner(List<Car> cars){
        System.out.println("최종 우승자: " + cars.get(0).getName());
    }
}
