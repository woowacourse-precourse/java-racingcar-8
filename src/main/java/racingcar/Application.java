package racingcar;

import game.Game;
import game.RacingGame;
import inputhandler.ConsoleInputHandler;
import racingcar.ioprocessor.input.RacingGameInputProcessor;
import racingcar.ioprocessor.output.RacingGameOutputProcessor;
import racingcar.movingmethod.RandomSixtyPercentMovingMethod;
import racingcar.racingcar.RacingCar;

public class Application {
    public static void main(String[] args) {
        Game<RacingCar> racingGame = new RacingGame(new RandomSixtyPercentMovingMethod(),
                new RacingGameInputProcessor(new ConsoleInputHandler()), new RacingGameOutputProcessor());
        racingGame.execute();
    }

}
