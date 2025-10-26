package racingcar.interfaces.adapter.outbound.output;

import racingcar.application.port.outbound.RaceOutput;
import racingcar.domain.car.Name;
import racingcar.domain.race.RaceResult;
import racingcar.domain.race.Snapshot;
import racingcar.interfaces.adapter.outbound.*;

import java.util.List;

public class ConsoleRacePresenter implements RaceOutput {
    private final DtoMapper dtoMapper;

    public ConsoleRacePresenter(DtoMapper dtoMapper) {
        this.dtoMapper = dtoMapper;
    }

    @Override
    public void carNamePrompt() {
        System.out.println(OutputMessages.RACING_CAR_NAME_PROMPT.formatObject());
    }

    @Override
    public void raceExecutorPrompt() {
        System.out.println(OutputMessages.RACING_CAR_MOVE_PROMPT.formatObject());
    }

    @Override
    public void racingResult(RaceResult raceResult) {
        raceBody(raceResult.snapshots());
        displayWinners(raceResult.winners());
    }

    private void raceBody(List<List<Snapshot>> snapshots) {
        System.out.print(OutputMessages.RACING_DISPLAY_HEADER.formatObject());
        dtoMapper.toSnapshotsDto(snapshots).forEach(this::displaySnapshot);
    }

    private void displaySnapshot(List<SnapshotDto> snapshots) {
        snapshots.forEach(snapshot -> System.out.print(OutputMessages.RACING_DISPLAY_BODY.formatObject(snapshot.name(), snapshot.move())));
        System.out.println();
    }
    private void displayWinners(List<Name> winners) {
        WinnersDto winnersDto = dtoMapper.winnersDto(winners);
        System.out.print(OutputMessages.RACING_WINNER_DISPLAY.formatObject(winnersDto.winners()));
    }

}
