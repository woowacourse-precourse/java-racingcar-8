package racingcar.interfaces.adapter.outbound;

import racingcar.domain.car.RaceResult;
import racingcar.domain.car.Snapshot;

import java.util.List;

public class DtoMapper {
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
        return String.join(",", winners);
    }
}
