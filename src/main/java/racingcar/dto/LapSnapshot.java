package racingcar.dto;

/**
 * 자동차의 이름과 해당 시점의 랩 정보를 담는 스냅샷 DTO
 */
public final class LapSnapshot {

    // ===== Fields =====

    private final String carName;
    private final int laps;

    // ===== Constructor =====

    public LapSnapshot(String carName, int laps) {
        this.carName = carName;
        this.laps = laps;
    }

    // ===== Getter =====

    public String getCarName() {
        return carName;
    }

    public int getLaps() {
        return laps;
    }
}
