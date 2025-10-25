package racingcar.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import racingcar.domain.Car;
import racingcar.domain.Track;

public class RacingGame {
    // Constants

    // Fields
    private final Track track;
    private final int attempts;
    private final List<LapRecord> records;
    private final List<LapSnapshotGroup> historyByLap = new ArrayList<>();

    // Public constructor
    public RacingGame(List<Car> providedParticipants, Track providedTrack, int providedAttempts) {
        validateAttemptsIsPositive(providedAttempts);
        this.track = Objects.requireNonNull(providedTrack, "Track은 null일 수 없습니다.");
        this.records = wrapAsRecords(providedParticipants);
        this.attempts = providedAttempts;
    }

    // Public methods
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
                    record.syncFromCar(track.getLength());
                }
            }
            captureLapSnapshot(i);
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

    public int getDistanceOf(String carName) {
        for (LapRecord record : records) {
            if (record.getName().equals(carName)) {
                return record.getSegment();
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
            int aScore = a.getLap() + a.getSegment();
            int bScore = b.getLap() + b.getSegment();
            return Integer.compare(bScore, aScore);
        });

        int topScore = snapshot.getFirst().getLap() + snapshot.getFirst().getSegment();
        List<String> winners = new ArrayList<>();
        for (LapRecord record : snapshot) {
            int score = record.getLap() + record.getSegment();
            if (topScore != score) {
                break;
            }
            winners.add(record.getName());
        }
        return winners;
    }

    // Private methods
    private List<LapRecord> wrapAsRecords(List<Car> participants) {
        validateNoDuplicateNames(participants);
        List<LapRecord> list = new ArrayList<>();
        for (Car car : participants) {
            list.add(new LapRecord(car, 0, 0));
        }
        return list;
    }

    private void captureLapSnapshot(int lapIndex) {
        List<LapSnapshot> lapView = new ArrayList<>();
        for (LapRecord record : records) {
            lapView.add(new LapSnapshot(
                    lapIndex,
                    record.getName(),
                    record.getRaceProgress(),
                    record.getLap(),
                    record.getSegment()
            ));
        }
        historyByLap.add(new LapSnapshotGroup(lapIndex, lapView));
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

    // Inner types
    private static class LapRecord {
        // Constants

        // Fields
        private final Car car;
        private int baselineDistance;
        private int lap;
        private int segment;

        // Public constructor
        private LapRecord(Car providedCar, int providedCarLap, int providedCarDistance) {
            this.car = providedCar;
            this.lap = providedCarLap;
            this.segment = providedCarDistance;
            this.baselineDistance = this.car.getDistance();
        }

        private void initialize() {
            this.baselineDistance = this.car.getDistance();
            this.lap = 0;
            this.segment = 0;
        }

        private void syncFromCar(int trackLength) {
            int raceProgress = car.getDistance() - baselineDistance;
            if (raceProgress < 0) {
                raceProgress = 0;
            }
            this.lap = raceProgress / trackLength;
            this.segment = raceProgress % trackLength;
        }

        private int getLap() {
            return lap;
        }

        private int getSegment() {
            return segment;
        }

        private String getName() {
            return car.getName();
        }

        private int getRaceProgress() {
            return car.getDistance() - baselineDistance;
        }
    }

    public static final class LapSnapshot {
        // Constants

        // Fields
        private final int lapIndex;
        private final String carName;
        private final int raceProgress;
        private final int lap;
        private final int segment;

        // Public constructor
        public LapSnapshot(
                int providedLapIndex,
                String providedCarName,
                int providedRaceProgress,
                int providedLap,
                int providedSegment) {
            this.lapIndex = providedLapIndex;
            this.carName = providedCarName;
            this.raceProgress = providedRaceProgress;
            this.lap = providedLap;
            this.segment = providedSegment;

        }

        // Public methods
        public int getLapIndex() {
            return lapIndex;
        }

        public String getCarName() {
            return carName;
        }

        public int getRaceProgress() {
            return raceProgress;
        }

        public int getLap() {
            return lap;
        }

        public int getSegment() {
            return segment;
        }
    }

    public static final class LapSnapshotGroup {
        // Constants

        // Fields
        private final int roundIndex;
        private final List<LapSnapshot> snapshots;

        // Public constructor
        public LapSnapshotGroup(int roundIndex, List<LapSnapshot> snapshots) {
            this.roundIndex = roundIndex;
            this.snapshots = Objects.requireNonNull(snapshots, "LapSnapshot은 null일 수 없습니다.");
        }

        // Public methods
        public int getRoundIndex() {
            return roundIndex;
        }

        public List<LapSnapshot> getSnapshots() {
            return snapshots;
        }
    }
}