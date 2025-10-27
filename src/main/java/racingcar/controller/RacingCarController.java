package racingcar.controller;

import racingcar.view.InputView;
import racingcar.view.OutputView;
import racingcar.domain.Car;
import racingcar.domain.RacingGame;
import racingcar.validator.InputValidator;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.Set;
import java.util.HashSet;

public class RacingCarController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingCarController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        // 입력 및 객체 생성
        List<Car> cars = createCarsFromInput();
        int attemptCount = getvalidateAttemptCountFromInput();
        RacingGame racingGame = new RacingGame(cars);

        // 게임 실행
        outputView.printResultMessage();
        for(int i = 0; i < attemptCount; i++) {
            racingGame.playRound();
            List<Car> currentCars = racingGame.getCars();
            for (Car car : currentCars) {
                String carStatus = formatCarStatus(car);
                outputView.printCarStatus(carStatus);
            }
            System.out.println("\n");
        }

        // 최종 우승자 출력
        List<String> winners = racingGame.getWinners();
        String winnerList = String.join(", ", winners);
        outputView.printWinners(winnerList);
    }

    private List<Car> createCarsFromInput() {
        String carNamesInput = inputView.readCarNames();
        InputValidator.validateCarNames(carNamesInput);

        return Arrays.stream(carNamesInput.split(","))
                .map(String::trim)
                .map(Car::new)
                .collect(Collectors.toList());
    }

    private int getvalidateAttemptCountFromInput() {
        String attemptCountInput = inputView.readAttemptCount();
        return InputValidator.validateAttemptCount(attemptCountInput);
    }

    private String formatCarStatus(Car car) {
        String progress = "-".repeat(car.getPosition());
        return car.getName() + " : " + progress;
    }
}