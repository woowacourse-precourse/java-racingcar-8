package racingcar.view;

import racingcar.domain.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class OutputView {

    public void printProcess(List<Car> cars){
        cars.forEach(car ->
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()))
        );
        System.out.println();
    }

    public void printWinner(List<Car> cars){
        String winners = cars.stream()
                        .map(Car::getName)
                        .collect(Collectors.joining(", "));

        System.out.println("최종 우승자 : "+winners);
    }

}
