package racingcar.model;

public class Round {

    private static final int MINIMUM_ROUND_NUMBER = 1;

    private final int round;

    private Round(int round) {
        this.round = round;
    }

    public static Round from(int roundNumber) {
        validateRoundNumberIsPositive(roundNumber);
        return new Round(roundNumber);
    }

    private static void validateRoundNumberIsPositive(int round) {
        if (round < MINIMUM_ROUND_NUMBER) {
            throw new IllegalArgumentException("시도할 횟수는 " + MINIMUM_ROUND_NUMBER + " 이상의 정수여야 합니다.");
        }
    }

    public int getRound() {
        return round;
    }
}
