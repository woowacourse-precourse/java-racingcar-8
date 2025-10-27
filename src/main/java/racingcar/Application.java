package racingcar;

import static racingcar.InputView.inputCar;
import static racingcar.InputView.inputNumber;
import static racingcar.OutputView.printWinners;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        List<Car> cars = inputCar();
        int number = inputNumber();
        Game game = new Game();
        List<Car> winners = game.startGame(cars, number);
        printWinners(winners);
    }
}
