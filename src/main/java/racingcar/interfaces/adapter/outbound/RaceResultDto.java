package racingcar.interfaces.adapter.outbound;

import java.util.List;

public record RaceResultDto(List<List<SnapshotDto>> snapshotDtos, String winners) {
}
