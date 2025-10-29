package racingcar.view;


import racingcar.domain.Car;

import java.util.List;

public class OutputView {

    public static void printRaceProgress(List<Car> carList){
        carList.forEach(c ->
                System.out.println(c.getName() + " : " + "-".repeat(c.getMovePosition())));
        System.out.println();
    }

    public static void printWinner(List<String> winnerCarNameList){
        System.out.println("최종 우승자 : " + String.join(", ", winnerCarNameList));
    }
}
