package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        InputView input = new InputView();
        ResultView result = new ResultView();

        String[] names = input.inputCarNames();
        int count = input.inputAttemptCount();

        RacingGame game = new RacingGame(names, count);
        game.startGame(result);
        result.printWinners(game.getWinners());

        Console.close();
    }
}
