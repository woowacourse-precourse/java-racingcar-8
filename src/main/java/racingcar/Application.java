package racingcar;

import game.RacingGame;
import inputhandler.ConsoleInputHandler;
import racingcar.ioprocessor.input.RacingGameInputProcessor;
import racingcar.ioprocessor.output.RacingGameOutputProcessor;
import racingcar.movestrategy.RandomSixtyPercentMoveStrategy;

public class Application {
    public static void main(String[] args) {
        RacingGame racingGame = new RacingGame(new RandomSixtyPercentMoveStrategy(),
                new RacingGameInputProcessor(new ConsoleInputHandler()), new RacingGameOutputProcessor());
        racingGame.execute();
    }

}
