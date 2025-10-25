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
}
