package racingcar.view;

import racingcar.controller.RaceResult;
import racingcar.controller.RacingGame;

public class OutputView {
    public void print(RaceResult result) {

        System.out.println("\n실행 결과");
        for (RacingGame.LapSnapshotGroup group : result.getTimeline()) {
            for (RacingGame.LapSnapshot snap : group.getSnapshots()) {
                System.out.println(snap.getCarName() + " : " + "-".repeat(snap.getRaceProgress()));
            }
            System.out.println();
        }

        System.out.println("최종 우승자 : " + String.join(", ", result.getWinners()));
    }
}
