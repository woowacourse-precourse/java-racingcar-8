package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final List<Car> cars;
    private final int attemptCount;

    public RacingGame(List<Car> cars, int attemptCount) {
        validateCars(cars);
        validateAttemptCount(attemptCount);
        this.cars = cars;
        this.attemptCount = attemptCount;
    }

    private void validateCars(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException("자동차 목록이 비어있습니다.");
        }
    }

    private void validateAttemptCount(int attemptCount) {
        if (attemptCount < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    public List<Car> getCars() {
        return cars;
    }

    public int getAttemptCount() {
        return attemptCount;
    }

    public void playOneRound() {
        for (Car car : cars) {
            car.tryMove();
        }
    }

    public void playAllRounds() {
        for (int i = 0; i < attemptCount; i++) {
            playOneRound();
        }
    }

    public void startGame() {
        System.out.println("실행 결과");
        for (int round = 1; round <= attemptCount; round++) {
            playOneRound();
            printRoundResult();
        }
        printWinner();
    }

    private void printRoundResult() {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + car.getPositionString());
        }
        System.out.println();
    }

    private void printWinner() {
        List<String> winners = findWinners();
        String winnerNames = String.join(", ", winners);
        System.out.println("최종 우승자 : " + winnerNames);
    }

    private List<String> findWinners() {
        int maxPosition = findMaxPosition();
        List<String> winners = new ArrayList<>();
        
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }
        
        return winners;
    }

    private int findMaxPosition() {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }
}
