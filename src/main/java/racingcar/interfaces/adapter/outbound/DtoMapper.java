package racingcar.interfaces.adapter.outbound;

import racingcar.domain.race.Snapshot;

import java.util.List;

public class DtoMapper {
    private static final String MOVE_HYPHEN = "-";
    private final WinnersFormatter winnersFormatter;

    public DtoMapper(WinnersFormatter winnersFormatter) {
        this.winnersFormatter = winnersFormatter;
    }

    public List<List<SnapshotDto>> toSnapshotsDto(List<List<Snapshot>> snapshots) {
        return snapshots.stream()
                .map(this::toSnapshotDto)
                .toList();
    }
    public WinnersDto winnersDto(List<String> winners) {
        return new WinnersDto(winnersFormatter.format(winners));
    }
    private List<SnapshotDto> toSnapshotDto(List<Snapshot> snapshots) {
        return snapshots.stream()
                .map(snapshot -> new SnapshotDto(snapshot.name(), convert(snapshot.moveCount())))
                .toList();

    }
    private String convert(int moveCount) {
        return MOVE_HYPHEN.repeat(moveCount);
    }
}
