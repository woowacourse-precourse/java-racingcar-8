package racingcar.model;

import racingcar.model.dto.RaceSnapshotDTO;

import java.util.List;

public record RaceResult(
        List<List<RaceSnapshotDTO>> snapshots,
        List<RaceSnapshotDTO> winners
) {
    public RaceResult {
        snapshots = snapshots.stream()
                .map(List::copyOf)
                .toList();

        winners = List.copyOf(winners);
    }
}