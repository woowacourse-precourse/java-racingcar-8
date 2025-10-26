package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.Arrays;

public class Application {

    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");

        String input = Console.readLine();
        String[] carNames = splitCarNames(input);

        Car[] cars = new Car[carNames.length];
        for (int i = 0; i < carNames.length; i++) {
            cars[i] = new Car(carNames[i]);
        }

        System.out.println("시도할 횟수는 몇 회인가요?");

        String attemptInput = Console.readLine();
        int attempts = parseAttemptInput(attemptInput);

        System.out.println("실행 결과");
        for (int i = 0; i < attempts; i++) {
            for (Car car : cars) {
                car.randomMove();
                System.out.println(car);
            }
            System.out.println();
        }

        printFinalWinners(cars);
    }

    private static String[] splitCarNames(String input) {
        String[] names = input.split(",");
        String[] trimmedNames = Arrays.stream(names).map(String::trim).toArray(String[]::new);

        for (String name : trimmedNames) {
            if (name.isEmpty() || name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하만 가능합니다.");
            }
        }

        return trimmedNames;
    }

    private static int parseAttemptInput(String input) {
        try {
            int attempts = Integer.parseInt(input);

            if (attempts <= 0) {
                throw new IllegalArgumentException("시도 횟수는 양의 정수여야 합니다.");
            }

            return attempts;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

    private static void printFinalWinners(Car[] cars) {
        ArrayList<String> winners = new ArrayList<>();

        int maxMove = Arrays.stream(cars)
                .mapToInt(Car::getMoveCount)
                .max()
                .orElse(0);

        for (Car car : cars) {
            if (car.getMoveCount() == maxMove) {
                winners.add(car.getName());
            }
        }

        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
