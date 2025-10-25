package racingcar.io;

import java.util.List;

public class OutputView {

    public void printExecutionHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public void printRoundResult(List<String> lines) {
        for (String line : lines) {
            System.out.println(line);
        }
        System.out.println();
    }

    public void printWinners(String winnersLine) {
        System.out.println(winnersLine);
    }
}
