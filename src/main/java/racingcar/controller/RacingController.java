package racingcar.controller;

import java.util.List;
import racingcar.model.Car;
import racingcar.model.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {
    public void run() {
        List<String> names = InputView.readCarName();
        int rounds = InputView.readRound();

        List<Car> cars = names.stream().map(Car::new).toList();
        RacingGame game = new RacingGame(cars);

        System.out.println("실행 결과");
        for (int i = 0; i < rounds; i++) {
            game.playRound();
            OutputView.printRoundResult(game.getCars());
        }
        OutputView.printWinners(game.getWinners());
    }
}