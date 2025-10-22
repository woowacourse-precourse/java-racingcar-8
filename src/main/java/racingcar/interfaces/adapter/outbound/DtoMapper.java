package racingcar.interfaces.adapter.outbound;

import racingcar.domain.race.RaceResult;
import racingcar.domain.race.Snapshot;

import java.util.List;

public class DtoMapper {
    private static final String WINNERS_DELIMITER = ", ";
    public RaceResultDto toDto(RaceResult raceResult) {
        List<List<SnapshotDto>> snapshotDtos = raceResult.snapshots().stream()
                .map(this::toSnapShotDto)
                .toList();
        return new RaceResultDto(snapshotDtos, commaWinnersJoiner(raceResult.winners()));
    }

    private List<SnapshotDto> toSnapShotDto(List<Snapshot> snapshots) {
        return snapshots.stream()
                .map(x -> new SnapshotDto(x.name(), x.moveCount()))
                .toList();
    }
    private String commaWinnersJoiner(List<String> winners) {
        return String.join(WINNERS_DELIMITER, winners);
    }
}
