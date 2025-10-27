package racingcar;

public class RacingController {
    private final InputView inputView;

    private static final String INPUT_CAR_NAMES = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";

    public RacingController() {
        this.inputView = new InputView();
    }

    public void run() {
        String carNamesInput = inputView.readInput(INPUT_CAR_NAMES);
    }
}
