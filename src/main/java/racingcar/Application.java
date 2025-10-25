package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        try {
            run();
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
            throw e;
        }
    }

    private static void run() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        final String namesInput = Console.readLine();

        System.out.println("시도할 횟수는 몇 회인가요?");
        final String roundsInput = Console.readLine();

        final List<String> names = InputParser.parseCarNames(namesInput);
        final int rounds = InputParser.parseRounds(roundsInput);

        final List<Car> cars = names.stream().map(Car::new).collect(Collectors.toList());
        final RacingGame game = new RacingGame(
                cars,
                new MissionUtilsNumberGenerator(),
                new DefaultMoveRule()
        );

        System.out.println();
        System.out.println("실행 결과");

        game.run(rounds, Application::printRound);

        final List<String> winners = game.getWinnerNames();
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

    private static void printRound(final List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }
}
