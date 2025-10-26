package racingcar.interfaces.adapter.outbound.output;

import racingcar.domain.race.RaceResult;
import racingcar.domain.race.Snapshot;
import racingcar.interfaces.adapter.outbound.OutputMessages;
import racingcar.interfaces.adapter.outbound.WinnersFormatter;

import java.util.List;

public class ConsoleRacePresenter {
    private final WinnersFormatter winnersFormatter;

    public ConsoleRacePresenter(WinnersFormatter winnersFormatter) {
        this.winnersFormatter = winnersFormatter;
    }

    public void carNamePrompt() {
        System.out.println(OutputMessages.RACING_CAR_NAME_PROMPT.formatObject());
    }

    public void raceExecutorPrompt() {
        System.out.println(OutputMessages.RACING_CAR_MOVE_PROMPT.formatObject());
    }

    public void racingResult(RaceResult raceResult) {
        System.out.print(OutputMessages.RACING_DISPLAY_HEADER.formatObject());
        raceResult.snapshots().forEach(this::displaySnapshot);
        String winners = winnersFormatter.format(raceResult.winners());
        System.out.print(OutputMessages.RACING_WINNER_DISPLAY.formatObject(winners));
    }

    private void displaySnapshot(List<Snapshot> snapshots) {
        snapshots.forEach(snapshot -> {
            String hyphen = convert(snapshot.moveCount());
            System.out.print(OutputMessages.RACING_DISPLAY_BODY.formatObject(snapshot.name(), hyphen));
        });
        System.out.println();
    }

    private String convert(int count) {
        return "-".repeat(count);
    }
}
