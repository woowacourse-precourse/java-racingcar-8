package racingcar;

import game.RacingGame;
import inputhandler.ConsoleInputHandler;
import racingcar.ioprocessor.input.RacingGameInputProcessor;
import racingcar.ioprocessor.output.RacingGameOutputProcessor;
import racingcar.movingmethod.RandomSixtyPercentMovingMethod;

public class Application {
    public static void main(String[] args) {
        RacingGame racingGame = new RacingGame(new RandomSixtyPercentMovingMethod(),
                new RacingGameInputProcessor(new ConsoleInputHandler()), new RacingGameOutputProcessor());
        racingGame.execute();
    }

}
