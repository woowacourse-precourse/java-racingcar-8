package racingcar;


import camp.nextstep.edu.missionutils.Console;

public class Application {
    private final static RacingCarGame racingCarGame = new RacingCarGame();

    public static void main(String[] args) {
        racingCarGame.play();
    }
}
