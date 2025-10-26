package racingcar.domain;

public class Round {
    private final int roundNumber;
    private int currentRound;

    public Round(String roundNumber) {
        validate(roundNumber);
        this.roundNumber = Integer.parseInt(roundNumber);
        this.currentRound = 0;
    }

    public static Round from(String roundNumber) {
        return new Round(roundNumber);
    }

    public boolean next() {
        return currentRound++ < roundNumber;
    }

    private void validate(String roundNumber) {
        if (roundNumber == null || roundNumber.isBlank()) {
            throw new IllegalArgumentException("차수는 공백일 수 없습니다");
        }

        int parsedRound;

        try {
            parsedRound = Integer.parseInt(roundNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("차수는 숫자여야 합니다");
        }

        if (parsedRound <= 0) {
            throw new IllegalArgumentException("차수는 양수여야 합니다");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Round round = (Round) o;
        return roundNumber == round.roundNumber;
    }

    @Override
    public int hashCode() {
        return roundNumber;
    }
}
