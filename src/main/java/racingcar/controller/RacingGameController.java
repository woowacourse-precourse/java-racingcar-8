package racingcar.controller;

import java.util.List;
import racingcar.dto.CarNames;
import racingcar.dto.Cars;
import racingcar.dto.Winners;
import racingcar.model.Car;
import racingcar.service.MoveStrategy;
import racingcar.service.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final MoveStrategy moveStrategy;

    public RacingGameController(InputView inputView, OutputView outputView,
                                MoveStrategy moveStrategy) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.moveStrategy = moveStrategy;
    }

    public void run() {
        try {
            Cars cars = createCars();
            int attempt = readAttempt();

            RacingGame racingGame = new RacingGame(moveStrategy);

            // 라운드 실행
            executeGame(racingGame, cars, attempt);

            // 우승자 가져오기 -> 이걸 여기서 하는게 맞느가?
            Winners winners = getWinner(cars);

            // 출력
            outputView.printResult(winners);
        } catch (IllegalArgumentException e) {
            outputView.printErrorMessage(e.getMessage());
            throw e;
        }
    }

    private Cars createCars() {
        CarNames carNames = inputView.readCarNames();
        return convertToCars(carNames);
    }

    private Cars convertToCars(CarNames carNames) {
        List<Car> cars = carNames.getCarNames().stream()
                                 .map(Car::new)
                                 .toList();
        return new Cars(cars);
    }

    private int readAttempt() {
        return inputView.readNumberOfAttempt();
    }

    private void executeGame(RacingGame racingGame, Cars cars, int attempt) {
        for (int i = 0; i < attempt; i++) {
            executeRound(racingGame, cars);
        }
    }

    private void executeRound(RacingGame racingGame, Cars cars) {
        racingGame.executeRound(cars);
        outputView.printRoundResult(cars);
    }

    // 이 부분을 controller 보다는 다른 곳에서 하는게 좋을 거 같다.
    private Winners getWinner(Cars cars) {
        int maxPosition = findMaxPosition(cars);

        List<String> winners = cars.getCars().stream()
                                   .filter(car -> car.getPosition() == maxPosition)
                                   .map(Car::getName)
                                   .toList();

        return new Winners(winners);
    }

    // 이걸도 여기서 하는 것 보단 다른 곳에서 하는게 좋을 거 같다.
    private int findMaxPosition(Cars cars) {
        return cars.getCars().stream()
                   .mapToInt(Car::getPosition)
                   .max()
                   .orElse(0);
    }
}
