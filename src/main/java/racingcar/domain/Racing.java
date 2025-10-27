package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.view.OutputView;

import java.util.List;
import java.util.function.IntSupplier;
import java.util.stream.Collectors;

public class Racing {
    private List<Car> cars;
    private int tryCount;
    private IntSupplier randomSupplier = () -> Randoms.pickNumberInRange(0, 9);

    void setRandomSupplier(IntSupplier supplier) {
        this.randomSupplier = supplier;
    }

    public void start(List<String> carNames, int tryCount) {
        this.tryCount = tryCount;
        this.cars = carNames.stream()
                            .map(Car::new)
                            .collect(Collectors.toList());

        runGame();
    }

    private void runGame() {
        System.out.println("실행 결과");
        for (int i = 0; i < tryCount; i++) {
            runRound();
        }
        printWinners();
    }

    private void runRound() {
        moveAllCars();
        OutputView.printProgress(cars);
    }

    private void moveAllCars() {
        for (Car car : cars) {
            int random = generateRandomNumber();
            car.move(random);
        }
    }

    private void printWinners() {
        int maxDistance = findMaxDistance();
        List<Car> winners = findWinners(maxDistance);
        String winnerNames = formatWinnerNames(winners);

        OutputView.printWinner(winnerNames);
    }

    private int findMaxDistance() {
        return cars.stream()
                .mapToInt(Car::getDistance)
                .max()
                .orElse(0);
    }

    private List<Car> findWinners(int maxDistance) {
        return cars.stream()
                .filter(car -> car.getDistance() == maxDistance)
                .toList();
    }

    private String formatWinnerNames(List<Car> winners) {
        return winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));
    }

    // 랜덤 숫자 출력
    private int generateRandomNumber() {
        return randomSupplier.getAsInt();
    }

    String getWinnersAsString() {
        int maxDistance = findMaxDistance();
        List<Car> winners = findWinners(maxDistance);
        return formatWinnerNames(winners);
    }
}
