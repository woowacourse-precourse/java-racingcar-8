package racingcar;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        String carNames = InputReader.readCarNames();
        String tryCountStr = InputReader.readTryCount();
        int tryCount = Integer.parseInt(tryCountStr);

        List<Car> cars = Car.createCars(carNames);
        RacingGame game = new RacingGame(cars);

        OutputPrinter.printStart();

        while(tryCount-- > 0){
            game.playGame();
            OutputPrinter.printRaceProgress(game.getCars());
        }

        List<String> winners = game.getWinners();
        OutputPrinter.printWinners(winners);
    }
}
