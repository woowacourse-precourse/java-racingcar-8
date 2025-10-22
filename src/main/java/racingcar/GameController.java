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
    }

    private String readCarName() {
        outputView.requestCarNames();
        return inputView.readLine().strip();
    }

}
