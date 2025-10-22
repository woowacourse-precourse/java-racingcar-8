package racingcar;

import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {
        //TODO: 실제 게임과 출력 구현
        Game game = new Game(Input.getCarNames(), Input.getAttempts());
        Output.printResult(game.getEntry(),game.getHistory(), game.getWinners());
    }
}

