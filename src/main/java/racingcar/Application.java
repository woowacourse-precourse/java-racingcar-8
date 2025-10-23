package racingcar;

import camp.nextstep.edu.missionutils.Console;
import game.RacingGame;
import racingcar.ioprocessor.ConsoleInputHandler;
import racingcar.movestrategy.RandomSixtyPercentMoveStrategy;

public class Application {
    public static void main(String[] args) {
        RacingGame racingGame = new RacingGame(new RandomSixtyPercentMoveStrategy(), new ConsoleInputHandler());
        racingGame.execute();
    }

}
