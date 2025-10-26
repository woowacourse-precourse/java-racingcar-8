package racingcar.dto;

import java.util.List;
import java.util.Objects;

/**
 * 한 라운드의 전체 스냅샷 묶음
 */
public final class LapSnapshotGroup {

    // ===== Fields =====

    private final List<LapSnapshot> snapshots;

    // ===== Constructor =====

    public LapSnapshotGroup(List<LapSnapshot> snapshots) {
        this.snapshots = Objects.requireNonNull(snapshots, "LapSnapshot은 null일 수 없습니다.");
    }

    // ===== Getter =====

    public List<LapSnapshot> getSnapshots() {
        return snapshots;
    }
}
