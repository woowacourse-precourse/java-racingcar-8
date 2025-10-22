package racingcar.game;

import java.util.ArrayList;
import java.util.List;
import racingcar.car.Car;
import racingcar.util.RandomNumberGenerator;
import racingcar.view.OutputView;

public class RacingCarGame {

    public static final int CAR_MOVE_STANDARD = 4;
    private final List<Car> cars;

    public RacingCarGame(List<Car> cars) {
        this.cars = cars;
    }

    public void executeRace(Integer trialCount) {
        for (int i = 0; i < trialCount; i++) {
            playRound();
            OutputView.printCurrentCarPosition(cars);
        }
    }

    private void playRound() {
        for (Car car : cars) {
            int randomNumber = RandomNumberGenerator.generateRandomNumber();
            if (randomNumber >= CAR_MOVE_STANDARD) {
                car.move();
            }
        }
    }

    public List<String> findWinners() {
        List<Car> sortedCars = cars.stream().sorted().toList();
        int winnerPosition = getWinnerPosition(cars);

        List<String> winners = new ArrayList<>();
        for (Car car : sortedCars) {
            if (car.getPosition() != winnerPosition) {
                break;
            }
            winners.add(car.getName());
        }
        return winners;
    }

    private int getWinnerPosition(List<Car> racingResult) {
        return racingResult.getFirst().getPosition();
    }

}
