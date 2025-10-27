package racingcar.interfaces.adapter.outbound;

import racingcar.domain.car.MoveCount;
import racingcar.domain.car.Name;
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
    public WinnersDto winnersDto(List<Name> winners) {
        List<String> toStringConvert = nameToStringConvert(winners);
        return new WinnersDto(winnersFormatter.format(toStringConvert));
    }

    private List<String> nameToStringConvert(List<Name> winners) {
        return winners.stream()
                .map(Name::getName)
                .toList();
    }
    private List<SnapshotDto> toSnapshotDto(List<Snapshot> snapshots) {
        return snapshots.stream()
                .map(snapshot -> new SnapshotDto(snapshot.name().getName(), convert(snapshot.moveCount())))
                .toList();

    }
    private String convert(MoveCount moveCount) {
        return MOVE_HYPHEN.repeat(moveCount.getCount());
    }
}
