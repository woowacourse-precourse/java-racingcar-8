package racingcar.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import racingcar.domain.Car;
import racingcar.domain.Track;

/**
 * 레이싱 게임의 실행과 결과 저장을 담당하는 클래스
 */
public class RacingGame {

    // ===== Fields =====

    private final Track track;
    private final int attempts;
    private final List<LapRecord> records;
    private final List<LapSnapshotGroup> historyByLap = new ArrayList<>();

    // ===== Constructor =====

    public RacingGame(List<Car> providedParticipants, Track providedTrack, int providedAttempts) {
        validateAttemptsIsPositive(providedAttempts);
        this.track = Objects.requireNonNull(providedTrack, "Track은 null일 수 없습니다.");
        this.records = wrapAsRecords(providedParticipants);
        this.attempts = providedAttempts;
    }

    // ===== Public Methods =====

    public void ready() {
        for (LapRecord record : records) {
            record.initialize();
        }
        historyByLap.clear();
    }

    public void play() {
        for (int i = 0; i <= attempts - 1; i++) {
            for (LapRecord record : records) {
                if (record.car.move()) {
                    record.syncFromCar(track.length());
                }
            }
            captureLapSnapshot();
        }
    }

    public int getLapOf(String carName) {
        for (LapRecord record : records) {
            if (record.getName().equals(carName)) {
                return record.getLap();
            }
        }
        throw new IllegalArgumentException("해당 이름의 자동차가 없습니다: " + carName);
    }

    public int getDistanceInLapOf(String carName) {
        for (LapRecord record : records) {
            if (record.getName().equals(carName)) {
                return record.getDistanceInLap();
            }
        }
        throw new IllegalArgumentException("해당 이름의 자동차가 없습니다: " + carName);
    }

    public List<LapSnapshotGroup> getHistory() {
        return new ArrayList<>(historyByLap); // 방어적 복사
    }

    public List<String> getWinners() {
        List<LapRecord> snapshot = new ArrayList<>(records);
        if (snapshot.isEmpty()) {
            return List.of();
        }
        snapshot.sort((a, b) -> {
            int aScore = a.getLap() * track.length() + a.getDistanceInLap();
            int bScore = b.getLap() * track.length() + b.getDistanceInLap();
            return Integer.compare(bScore, aScore);
        });

        int topScore = snapshot.getFirst().getLap() * track.length()
                + snapshot.getFirst().getDistanceInLap();

        List<String> winners = new ArrayList<>();
        for (LapRecord record : snapshot) {
            int score = record.getLap() * track.length()
                    + record.getDistanceInLap();
            if (topScore != score) {
                break;
            }
            winners.add(record.getName());
        }
        return winners;
    }

    // ===== Private Methods =====

    private List<LapRecord> wrapAsRecords(List<Car> participants) {
        validateNoDuplicateNames(participants);
        List<LapRecord> list = new ArrayList<>();
        for (Car car : participants) {
            list.add(new LapRecord(car));
        }
        return list;
    }

    private void captureLapSnapshot() {
        List<LapSnapshot> lapView = new ArrayList<>();
        for (LapRecord record : records) {
            lapView.add(new LapSnapshot(
                    record.getName(),
                    record.getLap()
            ));
        }
        historyByLap.add(new LapSnapshotGroup(lapView));
    }

    private void validateNoDuplicateNames(List<Car> participants) {
        int totalCount = participants.size();
        long uniqueNameCount = participants.stream()
                .map(Car::getName)
                .distinct()
                .count();

        if (totalCount > uniqueNameCount) {
            throw new IllegalArgumentException("중복된 자동차 이름이 존재합니다. 각 자동차 이름은 고유해야 합니다.");
        }
    }

    private void validateAttemptsIsPositive(int providedAttempts) {
        if (providedAttempts <= 0) {
            throw new IllegalArgumentException("시도 횟수는 0 이상 정수어야 합니다.");
        }
    }

    // ===== Inner Classes =====

    /**
     * 자동차의 현재 주행 상태를 추적하기 위한 내부 클래스
     */
    private static class LapRecord {

        // ===== Fields =====

        private final Car car;
        private int baselineDistance;
        private int lap;
        private int distanceInLap;

        // ===== Constructor =====

        private LapRecord(Car providedCar) {
            this.car = providedCar;
            this.lap = 0;
            this.distanceInLap = 0;
            this.baselineDistance = this.car.getDistance();
        }

        // ===== Behavior =====

        private void initialize() {
            this.baselineDistance = this.car.getDistance();
            this.lap = 0;
            this.distanceInLap = 0;
        }

        private void syncFromCar(int trackLength) {
            int raceProgress = car.getDistance() - baselineDistance;
            if (raceProgress < 0) {
                raceProgress = 0;
            }
            this.lap = raceProgress / trackLength;
            this.distanceInLap = raceProgress % trackLength;
        }

        // ===== Getter =====

        private int getLap() {
            return lap;
        }

        private int getDistanceInLap() {
            return distanceInLap;
        }

        private String getName() {
            return car.getName();
        }
    }

    /**
     * 자동차의 이름과 해당 시점의 랩 정보를 담는 스냅샷 DTO
     */
    public static final class LapSnapshot {

        // ===== Fields =====

        private final String carName;
        private final int laps;

        // ===== Constructor =====

        public LapSnapshot(String providedCarName, int providedLap) {
            this.carName = providedCarName;
            this.laps = providedLap;
        }

        // ===== Getter =====

        public String getCarName() {
            return carName;
        }

        public int getLaps() {
            return laps;
        }
    }

    /**
     * 한 라운드의 전체 스냅샷 묶음
     */
    public static final class LapSnapshotGroup {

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
}