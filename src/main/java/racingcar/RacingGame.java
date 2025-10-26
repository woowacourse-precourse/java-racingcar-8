package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private static final String POSITION_SYMBOL = "-";
    private static final String NAME_POSITION_SEPARATOR = " : ";
    private static final String WINNER_SEPARATOR = ", ";

    private final List<Car> cars;
    private final int roundCount;

    public RacingGame(List<String> carNames, int roundCount) {
        this.cars = createCars(carNames);
        this.roundCount = roundCount;
    }

    private List<Car> createCars(List<String> carNames) {
        List<Car> cars = new ArrayList<>();
        for (String name : carNames) {
            cars.add(new Car(name));
        }
        return cars;
    }

    public void play() {
        System.out.println("\n실행 결과");

        for (int round = 0; round < roundCount; round++) {
            playRound();
        }

        List<String> winners = findWinners();
        System.out.println("최종 우승자 : " + String.join(WINNER_SEPARATOR, winners));
    }

    private void playRound() {
        for (Car car : cars) {
            car.move();
        }

        for (Car car : cars) {
            System.out.println(car.getName() + NAME_POSITION_SEPARATOR + createPositionDisplay(car.getPosition()));
        }
        System.out.println();
    }

    private String createPositionDisplay(int position) {
        StringBuilder display = new StringBuilder();
        for (int i = 0; i < position; i++) {
            display.append(POSITION_SYMBOL);
        }
        return display.toString();
    }

    private List<String> findWinners() {
        int maxPosition = findMaxPosition();
        return findCarNamesAtPosition(maxPosition);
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

    private List<String> findCarNamesAtPosition(int position) {
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == position) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}
