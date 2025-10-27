package racingcar.controller;

import racingcar.model.Car;
import racingcar.service.CarFactory;
import racingcar.service.RaceService;
import racingcar.service.WinnerService;
import racingcar.service.move.RandomMoveStrategy;
import racingcar.support.MoveCountParser;
import racingcar.support.NameParser;
import racingcar.view.InputView;

import java.util.List;

/*
* 게임 전체의 흐름을 제어하는 컨트롤러 클래스
* - 사용자의 입력을 받고, 각 서비스들을 조합해 경주를 진행
* - 입력 -> 검증 -> 경주 실행 -> 우승자 출력의 전체 프로세스 관리
* */
public class GameController {
    private final InputView inputView;
    private final NameParser nameParser;
    private final MoveCountParser moveCountParser;
    private final CarFactory carFactory;
    private final RaceService raceService;
    private final WinnerService winnerService;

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

        raceService.runRace(cars, moveCount, new RandomMoveStrategy());
        winnerService.printWinners(cars);
    }
}