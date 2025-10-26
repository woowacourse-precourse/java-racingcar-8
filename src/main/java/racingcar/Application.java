package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        ConsoleInput input = new ConsoleInput();
        List<String> carNames = input.readCarNames();
        int rounds = input.readTryCount();

        List<Car> cars = new ArrayList<>();
        for (String name : carNames) {
            cars.add(new Car(name));
        }

        ConsoleOutput output = new ConsoleOutput();
        RaceGame game = new RaceGame(cars, output);

        System.out.println();
        System.out.println("실행 결과");
        game.run(rounds);
        System.out.println();

        WinnerDecider decider = new WinnerDecider();
        List<String> winners = decider.decideWinners(cars);
        output.printWinners(winners);
    }
}
