package racingcar.service;

import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class Race {

    private final List<Car> cars = new ArrayList<>();
    private final List<String> roundResults = new ArrayList<>();

    public Race(String[] carNames) {
        this.enrollCars(carNames);
    }

    public void play(int roundNum) {
        for (int i = 0; i < roundNum; i++) {
            this.go();
            this.saveCurrentResult();
        }
        this.endGame();
    }

    private void enrollCars(String[] carNames) {
        for (String carName : carNames) {
            Car newCar = new Car(carName);
            this.cars.add(newCar);
        }
    }

    private void go() {
        for (Car car : this.cars) {
            car.goOrStay();
        }
    }

    private void saveCurrentResult() {
        List<String> currentResult = new ArrayList<>();
        for (Car car : this.cars) {
            String status = car.getCurrentStatus();
            currentResult.add(status);
        }
        currentResult.add("\n");
        this.roundResults.add(String.join("\n", currentResult));
    }

    private List<String> findWinners() {
        int maxMoveCount = 0;
        List<String> winners = new ArrayList<>();
        for (Car car : this.cars) {
            if (car.getMoveCount() < maxMoveCount) continue;
            if (car.getMoveCount() > maxMoveCount) {
                maxMoveCount = car.getMoveCount();
                winners = new ArrayList<>(List.of(car.getName()));
            } else winners.add(car.getName());
        }
        return winners;
    }

    private void endGame() {
        OutputView.print("실행 결과");
        OutputView.printWithoutNewline(String.join("", this.roundResults));

        List<String> winners = findWinners();
        String winnerString = String.join(", ", winners);
        OutputView.print(String.format("최종 우승자 : %s", winnerString));

    }
}
