package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        View view = new View();
        InputValidator validator = new InputValidator();

        String carNames = "";
        String tryCount = "";

        try {
            carNames = view.readCarNames();
            validator.carNames(carNames);
        } catch (CarNamesException e) {
            throw new IllegalArgumentException(e.getMessage());
        }

        try {
            tryCount = view.readTryCount();
            validator.tryCount(tryCount);
        } catch (TryCountException e) {
            throw new IllegalArgumentException(e.getMessage());
        }

        List<Player> players = new ArrayList<>();
        for (String carName : carNames.split(",")) {
            players.add(new Player(carName));
        }

        GameManager gameManager = new GameManager(players, Integer.parseInt(tryCount));
        gameManager.startGame();
    }
}
