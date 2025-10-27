package racingcar;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            List<Car> cars = InputView.readCars();
            int attempts = InputView.readAttempts();

            System.out.println();
            System.out.println("실행 결과");

            RacingGame game = createGame(cars);
            play(game, cars, attempts);
            printWinners(cars);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }

    private static RacingGame createGame(List<Car> cars) {
        MovePolicy policy = new DefaultMovePolicy();
        NumberGenerator generator = new MissionUtilsGenerator();
        return new RacingGame(cars, policy, generator);
    }

    private static void play(RacingGame game, List<Car> cars, int attempts) {
        for (int i = 0; i < attempts; i++) {
            game.step();
            OutputView.printRound(cars);
        }
    }

    private static void printWinners(List<Car> cars) {
        List<String> winners = Winners.of(cars);
        OutputView.printWinners(winners);
    }
}
