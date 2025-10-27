package racingcar.game;

import racingcar.domain.Car;
import racingcar.input.AttemptCountInputHandler;
import racingcar.input.CarNamesInputHandler;
import racingcar.validation.AttemptCountValidator;
import racingcar.validation.CarNamesValidator;
import racingcar.view.RaceResultPrinter;
import racingcar.view.WinnerPrinter;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class RacingGame {

    private final CarNamesInputHandler carNamesInputHandler;
    private final AttemptCountInputHandler attemptCountInputHandler;
    private final RaceResultPrinter raceResultPrinter;
    private final WinnerPrinter winnerPrinter;
    private final RaceRound raceRound;
    private final WinnerFinder winnerFinder;

    public RacingGame() {
        this.carNamesInputHandler = new CarNamesInputHandler();
        this.attemptCountInputHandler = new AttemptCountInputHandler();
        this.raceResultPrinter = new RaceResultPrinter();
        this.winnerPrinter = new WinnerPrinter();
        this.raceRound = new RaceRound();
        this.winnerFinder = new WinnerFinder();
    }


    public void run() {
        List<Car> cars = createCars();
        int attemptCount = getAttemptCount();
        
        System.out.println("실행 결과");
        executeRacing(cars, attemptCount);
        
        List<String> winners = winnerFinder.findWinners(cars);
        winnerPrinter.print(winners);
    }

    private List<Car> createCars() {
        List<String> carNames = carNamesInputHandler.readCarNames();
        CarNamesValidator.validateCarNames(carNames);
        
        return carNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }

    private int getAttemptCount() {
        int attemptCount = attemptCountInputHandler.readAttemptCount();
        AttemptCountValidator.validateAttemptCount(attemptCount);
        return attemptCount;
    }

    private void executeRacing(List<Car> cars, int attemptCount) {
        IntStream.range(0, attemptCount)
                .forEach(i -> executeSingleRound(cars));
    }

    private void executeSingleRound(List<Car> cars) {
        raceRound.execute(cars);
        raceResultPrinter.printRoundResult(cars);
    }

}
