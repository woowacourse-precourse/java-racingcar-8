package racingcar.view.impl;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.Car;
import racingcar.view.IOHandler;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 콘솔을 통해 입출력을 수행하는 IOHandler 구현체.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.27
 */
public class ConsoleIOHandler implements IOHandler {

    @Override
    public String readCarNames() {
        System.out.println(PROMPT_CAR_NAMES);
        return Console.readLine();
    }

    @Override
    public String readRounds() {
        System.out.println(PROMPT_ROUNDS);
        return Console.readLine();
    }

    @Override
    public void printResultsHeader() {
        System.out.println(RESULTS_HEADER);
    }

    @Override
    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String dashes = "-".repeat(car.getPosition());
            System.out.printf("%s : %s\n", car.getName(), dashes);
        }
        System.out.println(); // 각 라운드 후 빈 줄 추가
    }

    @Override
    public void printWinners(List<Car> winners) {
        String winnerNames = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));
        System.out.println(WINNER_PREFIX + winnerNames);
    }
}
