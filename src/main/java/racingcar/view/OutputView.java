package racingcar.view;

public class OutputView {
    public void printRoundHeader() {
        System.out.println("실행 결과");
    }

    public void printCarStatus(String statusLine) {
        System.out.println(statusLine);
    }

    public void printWinners(String winners) {
        System.out.println(winners);
    }

    public void printBlankLine() {
        System.out.println();
    }
}
