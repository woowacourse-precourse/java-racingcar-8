package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.view.OutputView;

import java.util.List;
import java.util.stream.Collectors;

public class Racing {
    private List<Car> cars;
    private int tryCount;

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
            for (Car car : cars) {
                int random = generateRandomNumber();
                car.move(random);
            }
            // 진행 상황 출력
            OutputView.printProgress(cars);
        }

        printWinners();
    }

    private void printWinners() {
        int maxDistance = cars.stream()
                              .mapToInt(Car::getDistance)
                              .max()
                              .orElse(0);

        List<Car> winners = cars.stream()
                .filter(car -> car.getDistance() == maxDistance)
                .toList();

        String winnerNames = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));

        OutputView.printWinner(winnerNames);
    }

    // 랜덤 숫자 출력
    private int generateRandomNumber() {
        return Randoms.pickNumberInRange(0,9);
    }
}
