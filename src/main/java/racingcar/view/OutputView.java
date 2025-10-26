package racingcar.view;


import racingcar.domain.Car;

import java.util.List;

public class OutputView {

    public static void printRaceProgress(List<Car> carNames){
        carNames.forEach(c ->
                System.out.println(c.getName() + ":" + "-".repeat(c.getMovePosition())));
    }
}
