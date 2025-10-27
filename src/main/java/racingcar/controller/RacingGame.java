package racingcar.controller;

import camp.nextstep.edu.missionutils.Console;

import racingcar.domain.Cars;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.Arrays;
import java.util.List;

public class RacingGame {
    private Cars cars;
    private int attemptCount;

    public void run() {
        List<String> carNames = InputView.readCarNames();
        attemptCount = InputView.readAttemptCount();
        cars = new Cars(carNames);

        OutputView.printGameStart();
        playGame();
        printWinners();
    }

    private void initializeGame() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String inputNames = Console.readLine();
        List<String> carNames = parseCarNames(inputNames);

        System.out.println("시도할 횟수는 몇 회인가요?");
        attemptCount = parseAttemptCount(Console.readLine());

        cars = new Cars(carNames);
        System.out.println("\n실행 결과");
    }

    private List<String> parseCarNames(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 자동차 이름을 입력해야 합니다.");
        }
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .toList();
    }

    private int parseAttemptCount(String input) {
        try {
            int count = Integer.parseInt(input);
            if (count <= 0) {
                throw new IllegalArgumentException("[ERROR] 시도 횟수는 1회 이상이어야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 숫자여야 합니다.");
        }
    }

    private void playGame() {
        for (int i = 0; i < attemptCount; i++) {
            cars.moveAll();
            OutputView.printRaceResult(cars);
        }
    }

    private void printWinners() {
        List<String> winners = cars.findWinners();
        OutputView.printWinners(winners);
    }
}
