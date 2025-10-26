package racingcar.controller;

import racingcar.model.Car;
import racingcar.service.CarFactory;
import racingcar.service.RaceService;
import racingcar.service.WinnerService;
import racingcar.support.MoveCountParser;
import racingcar.support.NameParser;
import racingcar.view.InputView;

import java.util.List;

public class GameController {
    private InputView inputView;
    private NameParser nameParser;
    private MoveCountParser moveCountParser;
    private CarFactory carFactory;
    private RaceService raceService;
    private WinnerService winnerService;

    public GameController() {
        inputView = new InputView();
        nameParser = new NameParser();
        moveCountParser = new MoveCountParser();
        carFactory = new CarFactory();
        raceService = new RaceService();
        winnerService = new WinnerService();
    }

    public void run() {
        String carNames = inputView.readCarNames();
        List<String> names = nameParser.parse(carNames);
        List<Car> cars = carFactory.createCars(names);

        String rawMoveCount = inputView.readMoveCount();
        int moveCount = moveCountParser.parse(rawMoveCount);

        raceService.runRace(cars, moveCount);
        winnerService.printWinners(cars);
    }
}