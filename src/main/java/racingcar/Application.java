package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String nameLine = Console.readLine();
        List<String> names = parseNames(nameLine);

        System.out.println("시도할 횟수는 몇 회인가요?");
        String countLine = Console.readLine();
        int attemptCount = parseAttemptCount(countLine);

        RacingGame game = new RacingGame(names);

        System.out.println();
        System.out.println("실행 결과");
        for (int i = 0; i < attemptCount; i++) {
            game.moveOnce();
            for (Car car : game.getCars()) {
                System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
            }
            System.out.println();
        }

        int max = game.getCars().stream()
                .map(Car::getPosition)
                .max(Comparator.naturalOrder())
                .orElse(0);

        List<String> winners = game.getCars().stream()
                .filter(c -> c.getPosition() == max)
                .map(Car::getName)
                .collect(Collectors.toList());

        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

    static List<String> parseNames(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        return new ArrayList<>(Arrays.asList(line.split(",")));
    }

    static int parseAttemptCount(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("시도 횟수는 비어 있을 수 없습니다.");
        }
        String trimmed = line.trim();
        for (int i = 0; i < trimmed.length(); i++) {
            if (!Character.isDigit(trimmed.charAt(i))) {
                throw new IllegalArgumentException("시도 횟수는 자연수여야 합니다.");
            }
        }
        int value = Integer.parseInt(trimmed);
        if (value <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        return value;
    }
}