package racingcar.model;

public final class RaceCountValidator {

    private static final int MIN_ROUND_COUNT = 1;

    private RaceCountValidator() {
    }

    public static void validate(int raceCount) {
        if (raceCount < MIN_ROUND_COUNT) {
            throw new IllegalArgumentException("시도 횟수는 " + MIN_ROUND_COUNT + " 이상이어야 합니다.");
        }
    }
}
