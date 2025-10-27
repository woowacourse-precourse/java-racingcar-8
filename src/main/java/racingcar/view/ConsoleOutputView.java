package racingcar.view;

import java.util.List;

public class ConsoleOutputView implements OutputView{
    @Override
    public void printExecutionHeader() {
        System.out.println("\n실행 결과");
    }

    @Override
    public void printRound(List<String> roundSnapshots) {
        for (String line : roundSnapshots) {
            System.out.println(line);
        }
        System.out.println();

    }

    @Override
    public void printWinners(String winnersJoined) {
        System.out.println("최종 우승자 : " + winnersJoined);
    }
}