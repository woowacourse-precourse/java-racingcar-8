package racingcar.controller;

public final class RaceRequest {
    // Constants

    // Fields
    private final String[] carNames;
    private final int attempts;
    private final int trackLength;

    // Public constructor
    public RaceRequest(String[] providedCarNames, int providedAttempts, int providedTrackLength) {
        validateCarNames(providedCarNames);
        validateAttempts(providedAttempts);
        validateTrackLength(providedTrackLength);
        this.carNames = providedCarNames;
        this.attempts = providedAttempts;
        this.trackLength = providedTrackLength;
    }

    // Public methods
    public String[] getCarNames() {
        return carNames;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getTrackLength() {
        return trackLength;
    }

    // Private methods
    private static void validateCarNames(String[] names) {
        if (names == null || names.length == 0) {
            throw new IllegalArgumentException("자동차 이름은 최소 1대 이상이어야 합니다.");
        }
    }

    private static void validateAttempts(int attempts) {
        if (attempts <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }
    }

    private static void validateTrackLength(int trackLength) {
        if (trackLength <= 0) {
            throw new IllegalArgumentException("트랙 길이는 1 이상이어야 합니다.");
        }
    }
}
