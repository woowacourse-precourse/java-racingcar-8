package racingcar.presentaion;

import java.util.List;
import racingcar.domain.RacingRoundResult;
import racingcar.domain.RacingRoundResult.RacingRoundInfo;

public class OutputView {

    public void printDefaultMessage() {
        System.out.println("\n실행 결과");
    }

    public void printRoundsResult(List<RacingRoundResult> roundsResult) {
        for (RacingRoundResult round : roundsResult) {
            printRoundResult(round);
        }
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

    private void printRoundResult(RacingRoundResult roundResult) {
        for (RacingRoundInfo info : roundResult.getRacingRoundInfos()) {
            System.out.println(info.name() + " : " + "-".repeat(info.position()));
        }
        System.out.println();
    }
}
