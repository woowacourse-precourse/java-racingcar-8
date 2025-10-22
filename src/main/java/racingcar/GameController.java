package racingcar;

public class GameController {
    private final InputView inputView;
    private final OutputView outputView;

    public GameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        gameReady();

    }

    private void gameReady() {
        String userInput = readCarName();
        Cars cars = Cars.from(userInput);
    }

    private String readCarName() {
        outputView.requestCarNames();
        String userInput = inputView.readLine().strip();
        InputValidator.validateCarNamesInput(userInput);
        return userInput;
    }

}
