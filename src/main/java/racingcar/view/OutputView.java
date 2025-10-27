package racingcar.view;

import java.util.List;

public class OutputView {
    public void printExecutionHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }
    public void printRound(List<String> lines) {
        for (String line : lines) System.out.println(line);
    }
    public void printWinners(String csv) {
        System.out.println("최종 우승자 : " + csv);
    }
    public void println() { System.out.println(); }
}