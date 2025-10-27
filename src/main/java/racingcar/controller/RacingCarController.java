package racingcar.controller;

import racingcar.view.InputView;
import racingcar.view.OutputView;
import racingcar.domain.Car;
import racingcar.domain.RacingGame;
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
            printCurrentRoundStatus(racingGame.getCars());
        }

        // 최종 우승자 출력
        List<String> winners = racingGame.getWinners();
        String winnerList = String.join(", ", winners);
        outputView.printWinners(winnerList);
    }

    private List<Car> createCarsFromInput() {
        String carNamesInput = inputView.readCarNames();

        // 아무것도 입력하지 않은 경우
        if (carNamesInput == null || carNamesInput.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 반드시 입력해야 합니다.");
        }

        String[] names = carNamesInput.split(",");

        // 이름 중복 검사
        List<String> nameList = Arrays.asList(names);
        Set<String> nameSet = new HashSet<>(nameList);

        if (nameList.size() != nameSet.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }

        return nameList.stream()
                .map(String::trim)
                .map(this::validateCarNameAndCreate)
                .collect(Collectors.toList());
    }

    private Car validateCarNameAndCreate(String name) {
        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
        return new Car(name);
    }

    private int getvalidateAttemptCountFromInput() {
        String attemptCountInput = inputView.readAttemptCount();

        if (attemptCountInput == null || attemptCountInput.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수를 반드시 입력해야 합니다.");
        }

        try {
            int count = Integer.parseInt(attemptCountInput);
            if (count < 1) {
                throw new IllegalArgumentException("시도 횟수는 1 이상의 양수여야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다.");
        }
    }

    private String formatCarStatus(Car car) {
        String progress = "-".repeat(car.getPosition());
        return car.getName() + " : " + progress;
    }

    private void printCurrentRoundStatus(List<Car> cars) {
        for (Car car : cars) {
            String carStatus = formatCarStatus(car);
            outputView.printCarStatus(carStatus);
        }
        System.out.println("\n");
    }
}