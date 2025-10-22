package service;

import constant.StringConstant;
import domain.RacingCar;
import java.util.List;

public class ConsoleService {
    public void printInputCarNames() {
        System.out.println(StringConstant.InputCarName);
    }

    public void printInputGameRound() {
        System.out.println(StringConstant.InputGameRound);
    }

    public void printStatusOfCars(List<RacingCar> cars) {
        for (RacingCar car : cars) {
            printNameAndDistance(car);
        }
        System.out.println();
    }

    public void printNameAndDistance(RacingCar car) {
        String distance = "-".repeat(car.getForwardDistance());
        System.out.println(car.getName() + " : " + distance);
    }

    public void printGameResult() {
        System.out.println(StringConstant.GameResult);
    }

    public void printWinners(List<String> winners) {
        System.out.println(StringConstant.WinnerIs + String.join(", ", winners));
    }
}
