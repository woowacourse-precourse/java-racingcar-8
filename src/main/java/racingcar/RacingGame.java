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
        int gameRound;
        consoleService.printInputCarNames();
        List<RacingCar> cars = carService.createCarList();

        consoleService.printInputGameRound();
        gameRound = carService.getGameRound(Console.readLine());

        consoleService.printGameResult();
        while (gameRound > 0) {
            carService.moveCars(cars);
            consoleService.printStatusOfCars(cars);
            gameRound -= 1;
        }

        List<String> winners = carService.getWinners(cars);
        consoleService.printWinners(winners);
    }
}
