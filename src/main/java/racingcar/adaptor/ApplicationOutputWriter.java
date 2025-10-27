package racingcar.adaptor;

import static java.lang.System.out;

import racingcar.hexagon.domain.Car;
import racingcar.hexagon.domain.Cars;
import racingcar.hexagon.domain.Race;
import racingcar.hexagon.outbound.RaceBroadcaster;

public class ApplicationOutputWriter implements RaceBroadcaster {
    private final ScoreFormatter scoreFormatter;
    private final WinnerFormatter winnerFormatter;

    public ApplicationOutputWriter(ScoreFormatter scoreFormatter,
                                   WinnerFormatter winnerFormatter) {
        this.scoreFormatter = scoreFormatter;
        this.winnerFormatter = winnerFormatter;
    }

    @Override
    public void announceStart() {
        final String startMessage = "\n실행결과";
        out.println(startMessage);
    }

    @Override
    public void relayScore(Race race) {
        for (Car car : race.cars()) {
            String score = scoreFormatter.getScoreFormat(car);
            out.println(score);
        }

        out.println();
    }

    @Override
    public void announceResult(Race race) {
        Cars winners = race.getWinners();
        out.println(winnerFormatter.getWinnerFormat(winners));
    }

}
