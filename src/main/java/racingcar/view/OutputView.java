package racingcar.view;

public class OutputView {

    public static final String RESULT_MESSAGE = "실행 결과";
    public static final String STEP = "-";

    public void printResultMessage() {
        System.out.println(RESULT_MESSAGE);
    }

    public void printCarState(String carName, int moveCount) {
        String state = STEP.repeat(moveCount);
        System.out.println(carName + " : " + state);
    }

    public void printBlankLine() {
        System.out.println();
    }
}
