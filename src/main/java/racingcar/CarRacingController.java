package racingcar;

import java.util.List;

public class CarRacingController {

    private final TotalMoveCount totalMoveCount;
    private final Racers racers;
    private final LeaderBoard leaderBoard;

    private CarRacingController(TotalMoveCount totalMoveCount, Racers racers) {
        this.totalMoveCount = totalMoveCount;
        this.racers = racers;
        this.leaderBoard = new LeaderBoard();
    }

    public static CarRacingController of(final int totalMoveCount, final List<String> racerNames,
                                         final MoveStrategy moveStrategy) {
        return new CarRacingController(TotalMoveCount.of(totalMoveCount), Racers.of(racerNames, moveStrategy));
    }

    public void startRace() {

        for (int i = 0; i < totalMoveCount.getInt(); i++) {
            racers.signalToMove();
            leaderBoard.getRaceStatus(racers);
        }

        leaderBoard.showRaceHistory();
        leaderBoard.showWinner(racers);
    }

}
