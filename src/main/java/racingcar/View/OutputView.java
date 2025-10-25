package racingcar.View;

import racingcar.Model.RacingCar;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class OutputView {

    public void printTurnResult() {
        System.out.println("\n실행결과");;
    }

    public void printMoveCounts(ArrayList<RacingCar> racingCars) {
        for (int i=0;i<racingCars.size();i++) {
            System.out.print(racingCars.get(i).carName + " : ");
            for (int j=0;j<racingCars.get(i).moveCount;j++) {
                System.out.print("-");
            }
            System.out.println();
        }
        System.out.println();
    }

    public void printResult(List<RacingCar> winners) {
        String carNamesOfWinners = winners.stream().map(car -> car.carName).collect(Collectors.joining(", "));
        System.out.println("최종 우승자 : " + carNamesOfWinners);
    }
}
