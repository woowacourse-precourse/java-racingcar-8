package racingcar;

import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {
    ArrayList<String> names = Input.getCarNames();
    int attempts = Input.getAttempts();
    Game game = new Game(names,attempts);
    //TODO: output
    }
}

