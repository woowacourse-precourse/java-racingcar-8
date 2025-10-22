package racingcar;

import camp.nextstep.edu.missionutils.Console;
import domain.RacingCar;
import java.util.List;
import service.CarService;
import service.ConsoleService;

public class RacingGame {

    private final CarService carService;
    private final ConsoleService consoleService;

    public RacingGame() {
        carService = new CarService();
        consoleService = new ConsoleService();
    }

    public void run() {
        consoleService.printInputCarNames();
        List<RacingCar> cars = carService.createCarList();

        consoleService.printInputGameRound();
        Integer gameRound = Integer.valueOf(Console.readLine());
    }
}
