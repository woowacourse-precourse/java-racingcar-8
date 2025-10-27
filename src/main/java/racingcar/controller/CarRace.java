package racingcar.controller;

import racingcar.model.Car;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.NoSuchElementException;

public class CarRace {
    private final List<Car> cars = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    private List<String> carNames;
    private int raceAttemptCount;
    private List<String> winnerCarNames;

    public void receiveCarNamesInput() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String value = scanner.nextLine().trim();

        if (value.isEmpty()) {
            throw new IllegalArgumentException("경주할 자동차의 이름을 반드시 입력해주세요.");
        }

        carNames = Arrays.stream(value.split(","))
                .map(String::trim)
                .collect(Collectors.toList());

        if (carNames.stream().anyMatch(name -> name.length() > 5)) {
            throw new IllegalArgumentException("자동차 이름은 5글자 이하로 작성해주세요.");
        }
    }

    public void receiveCarRaceAttemptCountInput() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        raceAttemptCount = scanner.nextInt();
    }

    public void makeCarObjects() {
        for (int i = 0; i < carNames.size(); i++) {
            cars.add(new Car(i, carNames.get(i)));
        }
    }

    private void moveCars() {
        for (Car car : cars) {
            car.tryMove();
        }
    }

    public void doRace() {
        System.out.println("\n실행 결과");
        for (int i = 0; i < raceAttemptCount; i++) {
            moveCars();
            printRaceResult();
        }
    }

    private void printRaceResult() {
        for (Car car : cars) {
            System.out.println(car.getCarName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    public void setWinnerCarNames() {
        int maxPosition = cars.stream()
                .max(Comparator.comparingInt(Car::getPosition))
                .orElseThrow(NoSuchElementException::new)
                .getPosition();

        winnerCarNames = cars.stream()
                .filter(c -> c.getPosition() == maxPosition)
                .map(Car::getCarName)
                .collect(Collectors.toList());
    }

    public void printWinnerCarNames() {
        System.out.print("최종 우승자 : ");
        System.out.println(String.join(", ", winnerCarNames));
    }

    public void setCarNames(List<String> names) {
        this.carNames = names;
    }
}
