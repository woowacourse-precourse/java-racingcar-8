package racingcar.view;

import racingcar.domain.Car;

import java.util.ArrayList;
import java.util.List;

public class OutputView {

    public void printProcess(List<Car> cars){
        for(Car car : cars){
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    public void printWinner(List<Car> cars){
        List<String> winnerName = new ArrayList<>();

        for(Car car : cars){
            winnerName.add(car.getName());
        }
        String winners = String.join(", ", winnerName);

        System.out.println(winners);

    }

}
