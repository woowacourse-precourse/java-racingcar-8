package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Application {
    private static final InputValidator validator = new InputValidator();
    private static final View view = new View();
    private static final RandomNumberGenerator randomNumberGenerator = new RandomNumberGeneratorImpl();
    private static final OutputView outputView = new OutputView();

    public static void main(String[] args) {
        String carNames = readCarNames();
        int tryCount = readTryCount();
        List<Player> players = createPlayers(carNames);
        GameManager gameManager = new GameManager(players, tryCount, randomNumberGenerator);

        playGame(gameManager);
    }

    private static void playGame(GameManager gameManager) {
        outputView.printStartMessage();

        while (!gameManager.isGameOver()) {
            gameManager.playRound();
            outputView.printScoreboard(gameManager.getPlayers());
        }

        outputView.printWinners(gameManager.getWinners());
    }

    private static String readCarNames() {
        try {
            String input = view.readCarNames();
            validator.carNames(input);
            return input;
        } catch (CarNamesException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    private static int readTryCount() {
        try {
            String input = view.readTryCount();
            validator.tryCount(input);
            return Integer.parseInt(input);
        } catch (TryCountException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    private static List<Player> createPlayers(String carNames) {
        List<Player> players = new ArrayList<>();

        for (String carName : carNames.split(",")) {
            players.add(new Player(carName));
        }

        return players;
    }

}
