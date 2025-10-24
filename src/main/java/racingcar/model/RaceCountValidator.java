package racingcar.model;

public final class RaceCountValidator {

    private RaceCountValidator() {
    }

    public static void validate(int raceCount) {
        if (raceCount <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
}
