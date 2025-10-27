package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        try {
            System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
            List<String> carNameList = readAndValidateCarNames();

            System.out.println("시도할 횟수는 몇 회인가요?");
            int roundCount = readAndValidateRoundCount();

            List<Car> cars = carNameList.stream()
                    .map(Car::new)
                    .collect(Collectors.toList());

            RacingGame game = new RacingGame(cars);

            OutputView.printExecutionHeader();
            for (int i = 0; i < roundCount; i++) {
                game.playRound();
                OutputView.printRound(game.getCars());
            }

            OutputView.printWinners(game.getWinners());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }
    }

    public static List<String> readAndValidateCarNames() {
        String carName = Console.readLine();
        if (carName == null || carName.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }

        List<String> names = Arrays.stream(carName.split(","))
                .map(String::trim)
                .collect(Collectors.toList());

        for (String name : names) {
            if (name.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름에 빈 값은 허용되지 않습니다.");
            }

            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
            }
        }
        return names;
    }

    private static int readAndValidateRoundCount() {
        String input = Console.readLine();
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("시도횟수가 입력되지 않았습니다.");
        }

        String trimmed = input.trim();
        int value;
        try {
            value = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 양의 정수만 입력 가능합니다.");
        }

        if (value <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1회 이상이어야 합니다.");
        }
        return value;
    }
}
