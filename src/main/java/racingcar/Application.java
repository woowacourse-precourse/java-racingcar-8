package racingcar;

import camp.nextstep.edu.missionutils.Console;
import racingcar.controller.RacingGame;
import racingcar.view.Inputview;
import racingcar.view.Outputview;

public class Application {
    public static void main(String[] args) {
        try {
            Inputview inputview = new Inputview();
            Outputview outputview = new Outputview();
            RacingGame racingGame = new RacingGame(inputview, outputview);
            racingGame.run();
        } finally {
            Console.close();
        }
    }
}
