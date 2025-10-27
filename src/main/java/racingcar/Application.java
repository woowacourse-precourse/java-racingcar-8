package racingcar;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        Validator validator = new Validator();
        NumberGenerator numberGenerator = new RandomGenerator();

        Controller controller = new Controller(inputView, outputView, validator, numberGenerator);
        controller.doRace();
    }
}
