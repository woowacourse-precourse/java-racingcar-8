package racingcar.game;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import racingcar.domain.Car;
import racingcar.domain.Track;
import racingcar.dto.LapSnapshot;
import racingcar.dto.LapSnapshotGroup;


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
                if (record.moveIfPossible()) {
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
        return new ArrayList<>(historyByLap);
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
}