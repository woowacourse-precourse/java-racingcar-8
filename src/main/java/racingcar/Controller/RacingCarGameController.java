package racingcar.Controller;

import racingcar.Model.RacingCar;
import racingcar.View.InputView;
import racingcar.View.OutputView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RacingCarGameController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    ArrayList<RacingCar> racingCars = new ArrayList<>();

    public void play() {
        String[] carNames = inputView.getRacingCarsName();
        checkIfValidateNames(carNames);
        makeCarList(carNames);
        int tryCount = inputView.getTrtCount();
        playAllTurns(tryCount);
        printWinners();
    }

    void checkIfValidateNames(String[] carNames) {
        boolean isLongerThanLimit = Arrays.stream(carNames).anyMatch(s -> s.length() > 5);
        if (isLongerThanLimit) {
            throw new IllegalArgumentException();
        }
    }

    void makeCarList(String[] carNames) {
        for (String carName : carNames) {
            racingCars.add(new RacingCar(carName));
        }
    }

    void playAllTurns(int tryCount) {
        outputView.printTurnResult();
        for (int currentTurn = 1; currentTurn <= tryCount; currentTurn++) {
            for (RacingCar racingCar: racingCars) {
                racingCar.takeTurn();
            }
            outputView.printMoveCounts(racingCars);
        }
    }

    void printWinners() {
        int maxMoveCount = racingCars.stream().mapToInt(car -> car.moveCount).max().orElse(0);
        List<RacingCar> winners = racingCars.stream().filter(car -> car.moveCount == maxMoveCount).toList();
        outputView.printResult(winners);
    }
}
